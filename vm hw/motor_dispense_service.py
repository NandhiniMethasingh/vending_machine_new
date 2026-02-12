#!/usr/bin/env python3
"""
Industrial Vending Motor Service
ALWAYS prints all WebSocket received + sent messages
"""

from __future__ import annotations
import os
import json
import logging
import queue
import signal
import threading
import time
from dataclasses import dataclass
from typing import Dict

# ═══════════════════════════════════════════════════════════════
# CONFIG PATH (AUTO LOAD FROM SAME FOLDER)
# ═══════════════════════════════════════════════════════════════

BASE_DIR = os.path.dirname(os.path.abspath(__file__))
CONFIG_PATH = os.path.join(BASE_DIR, "config.json")

# ═══════════════════════════════════════════════════════════════
# LOGGING (ALWAYS PRINT INFO)
# ═══════════════════════════════════════════════════════════════

logging.basicConfig(
    level=logging.INFO,
    format="%(asctime)s %(levelname)-8s %(threadName)s %(message)s"
)

logger = logging.getLogger("motor_service")

# ═══════════════════════════════════════════════════════════════
# DEFAULTS
# ═══════════════════════════════════════════════════════════════

DEFAULT_DEBOUNCE_US   = 5000
DEFAULT_SPIN_MIN_TIME = 0.25
DEFAULT_IR_POLL_DELAY = 0.05
DEFAULT_HEARTBEAT_SEC = 300
DEFAULT_RECONNECT_SEC = 60
DEFAULT_HOST          = "127.0.0.1"
DEFAULT_PORT          = 8080
DEFAULT_DEVICE_ID     = "device_1"
DEFAULT_WS_PATH       = "/api/v1/ws/vending-raw"

# ═══════════════════════════════════════════════════════════════
# DEPENDENCIES
# ═══════════════════════════════════════════════════════════════

try:
    import lgpio
except Exception as e:
    raise RuntimeError("Install lgpio: sudo apt install python3-lgpio") from e

try:
    import websocket
except Exception as e:
    raise RuntimeError("Install websocket-client: pip install websocket-client") from e


# ═══════════════════════════════════════════════════════════════
# CONFIG VALIDATION
# ═══════════════════════════════════════════════════════════════

def validate_config(cfg: dict):
    if "motors" not in cfg or not isinstance(cfg["motors"], list):
        raise ValueError("Invalid or missing 'motors' section")

    for m in cfg["motors"]:
        for field in ["slot_id", "relay_pin", "sensor_pin"]:
            if field not in m:
                raise ValueError(f"Missing '{field}' in motor config: {m}")

    if "server" not in cfg:
        raise ValueError("Missing 'server' section")

    logger.info("Config validation successful")


# ═══════════════════════════════════════════════════════════════
# DATA CLASSES
# ═══════════════════════════════════════════════════════════════

@dataclass
class MotorConfig:
    slot_id: int
    relay_pin: int

@dataclass
class DispenseRequest:
    slot_id: int
    spins: int
    device_id: str


# ═══════════════════════════════════════════════════════════════
# MOTOR CONTROLLER
# ═══════════════════════════════════════════════════════════════

class MotorController:

    def __init__(self, h, cfg: MotorConfig,
                 rotation_pin: int,
                 ir_pin: int,
                 spin_min_time: float,
                 ir_poll_delay: float):

        self.h = h
        self.cfg = cfg
        self.rotation_pin = rotation_pin
        self.ir_pin = ir_pin
        self.spin_min_time = spin_min_time
        self.ir_poll_delay = ir_poll_delay
        self.lock = threading.Lock()

        lgpio.gpio_claim_output(self.h, cfg.relay_pin, 1)  # OFF (active-low)
        logger.info("Motor %d ready (relay=%d sensor=%d)",
                    cfg.slot_id, cfg.relay_pin, rotation_pin)

    def _relay(self, on: bool):
        lgpio.gpio_write(self.h, self.cfg.relay_pin, 0 if on else 1)

    def _wait_rotation(self, start_time):
        while lgpio.gpio_read(self.h, self.rotation_pin) == 0:
            time.sleep(0.001)

        while True:
            now = time.time()
            sensor_low = lgpio.gpio_read(self.h, self.rotation_pin) == 0
            if sensor_low and (now - start_time) >= self.spin_min_time:
                return
            time.sleep(0.001)

    def _wait_ir(self):
        logger.info("Slot %d waiting IR confirmation", self.cfg.slot_id)
        while lgpio.gpio_read(self.h, self.ir_pin) == 1:
            time.sleep(self.ir_poll_delay)
        logger.info("Slot %d IR confirmed", self.cfg.slot_id)

    def run(self, spins: int):
        with self.lock:
            for spin in range(spins):
                logger.info("Slot %d spin %d", self.cfg.slot_id, spin + 1)
                start = time.time()
                self._relay(True)
                time.sleep(0.15)
                self._wait_rotation(start)
                self._relay(False)
                self._wait_ir()

    def cleanup(self):
        self._relay(False)


# ═══════════════════════════════════════════════════════════════
# MOTOR SERVICE
# ═══════════════════════════════════════════════════════════════

class MotorService:

    def __init__(self, cfg: dict):
        self.queue = queue.Queue()
        self.stop_event = threading.Event()
        self.ws_client = None

        self.h = lgpio.gpiochip_open(cfg.get("chip", 0))

        self.ir_pin = int(cfg.get("ir_confirm_pin", 23))
        lgpio.gpio_claim_input(self.h, self.ir_pin, lgpio.SET_PULL_UP)

        self.controllers: Dict[int, MotorController] = {}

        for m in cfg["motors"]:
            slot_id = int(m["slot_id"])
            relay_pin = int(m["relay_pin"])
            sensor_pin = int(m["sensor_pin"])
            spin_min_time = float(m.get("min_spin_time", DEFAULT_SPIN_MIN_TIME))

            lgpio.gpio_claim_input(self.h, sensor_pin, lgpio.SET_PULL_UP)
            lgpio.gpio_set_debounce_micros(
                self.h, sensor_pin,
                cfg.get("debounce_micros", DEFAULT_DEBOUNCE_US)
            )

            self.controllers[slot_id] = MotorController(
                self.h,
                MotorConfig(slot_id, relay_pin),
                sensor_pin,
                self.ir_pin,
                spin_min_time,
                cfg.get("ir_poll_delay", DEFAULT_IR_POLL_DELAY)
            )

        threading.Thread(target=self._dispatcher, daemon=True).start()
        logger.info("MotorService ready")

    def set_ws_client(self, client):
        self.ws_client = client

    def enqueue(self, req: DispenseRequest):
        logger.info("Enqueued slot %d", req.slot_id)
        self.queue.put(req)

    def _dispatcher(self):
        while not self.stop_event.is_set():
            try:
                req = self.queue.get(timeout=0.5)
            except queue.Empty:
                continue

            try:
                self.controllers[req.slot_id].run(req.spins)
            except Exception as e:
                logger.error("Dispense error: %s", e)

            self.queue.task_done()

    def shutdown(self):
        self.stop_event.set()
        for c in self.controllers.values():
            c.cleanup()
        lgpio.gpiochip_close(self.h)


# ═══════════════════════════════════════════════════════════════
# WEBSOCKET CLIENT (ALWAYS PRINTS EVERYTHING)
# ═══════════════════════════════════════════════════════════════

class VendingWebSocketClient:

    def __init__(self, backend_url, machine_id,
                 motor_service,
                 ws_path):

        self.backend_url = backend_url
        self.machine_id = machine_id
        self.motor_service = motor_service
        self.ws_path = ws_path
        self.ws = None

    def _send(self, payload: dict):
        message = json.dumps(payload)
        logger.info("WS SENT >>> %s", message)
        self.ws.send(message)

    def _on_open(self, ws):
        logger.info("WebSocket connected")
        
        # Send CONNECT message to register machine ID
        connect_message = {
            "type": "CONNECT",
            "machine_id": self.machine_id,
            "data": {
                "status": "ready",
                "message": "Machine ready for vend requests"
            }
        }
        self._send(connect_message)

    def _on_message(self, ws, message):
        logger.info("WS RECEIVED >>> %s", message)

        try:
            data = json.loads(message)
            if data.get("type") == "VEND_REQUEST":
                vend_requests = data.get("data", [])
                if isinstance(vend_requests, list):
                    for vend in vend_requests:
                        slot_id = int(vend["slot_id"])
                        qty = int(vend.get("quantity", 1))
                        logger.info("Processing vend request: slot_id=%d, quantity=%d", slot_id, qty)
                        for _ in range(qty):
                            self.motor_service.enqueue(
                                DispenseRequest(slot_id, 1, self.machine_id)
                            )
                else:
                    # Fallback for single object format
                    slot_id = int(vend_requests["slot_id"])
                    qty = int(vend_requests.get("quantity", 1))
                    logger.info("Processing single vend request: slot_id=%d, quantity=%d", slot_id, qty)
                    for _ in range(qty):
                        self.motor_service.enqueue(
                            DispenseRequest(slot_id, 1, self.machine_id)
                        )
        except Exception as e:
            logger.error("WS processing error: %s", e)

    def _on_close(self, ws, code, msg):
        logger.warning("WebSocket closed")

    def connect(self):
        ws_url = f"{self.backend_url}{self.ws_path}"
        logger.info("Connecting to WebSocket: %s", ws_url)

        self.ws = websocket.WebSocketApp(
            ws_url,
            on_open=self._on_open,
            on_message=self._on_message,
            on_close=self._on_close
        )

        threading.Thread(
            target=self.ws.run_forever,
            daemon=True
        ).start()


# ═══════════════════════════════════════════════════════════════
# ENTRY POINT
# ═══════════════════════════════════════════════════════════════

def run():
    logger.info("Loading config from %s", CONFIG_PATH)

    if not os.path.exists(CONFIG_PATH):
        raise FileNotFoundError(f"Config not found: {CONFIG_PATH}")

    with open(CONFIG_PATH) as f:
        cfg = json.load(f)

    validate_config(cfg)

    server_cfg = cfg.get("server", {})

    backend_url = f"ws://{server_cfg.get('host', DEFAULT_HOST)}:{server_cfg.get('port', DEFAULT_PORT)}"
    machine_id = server_cfg.get("device_id", DEFAULT_DEVICE_ID)
    ws_path = server_cfg.get("ws_path", DEFAULT_WS_PATH)

    motor_service = MotorService(cfg)

    ws_client = VendingWebSocketClient(
        backend_url,
        machine_id,
        motor_service,
        ws_path
    )

    motor_service.set_ws_client(ws_client)

    def shutdown(*_):
        logger.info("Shutting down...")
        motor_service.shutdown()
        os._exit(0)

    signal.signal(signal.SIGINT, shutdown)
    signal.signal(signal.SIGTERM, shutdown)

    ws_client.connect()

    logger.info("Service running")
    while True:
        time.sleep(1)


if __name__ == "__main__":
    run()
