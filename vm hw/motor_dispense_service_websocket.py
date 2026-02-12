#!/usr/bin/env python3
"""
motor_dispense_service_websocket.py

- WebSocket-based communication with backend
- Auto-reconnection mechanism
- Sequential motor dispensing (ONE motor at a time)
- ONE spin at a time
- Rotation time measured per spin
- IR confirmation REQUIRED after every spin
- IR sensor is ACTIVE-LOW
- ACTIVE-LOW relay logic
"""

from __future__ import annotations
import os
os.chdir("/tmp")

import json
import logging
import queue
import signal
import threading
import time
import websocket
from dataclasses import dataclass
from typing import Dict, Optional

# --------------------------
# lgpio import
# --------------------------
try:
    import lgpio
except Exception as e:
    raise RuntimeError("Install python3-lgpio") from e

# --------------------------
# Logging
# --------------------------
logging.basicConfig(
    level=logging.INFO,
    format="%(asctime)s %(levelname)-8s %(threadName)s %(message)s"
)
logger = logging.getLogger("motor_service")

# --------------------------
# Defaults
# --------------------------
DEFAULT_DEBOUNCE_US = 5000
DEFAULT_SPIN_MIN_TIME_SEC = 2.5
IR_POLL_DELAY = 0.05
HEARTBEAT_INTERVAL = 30  # seconds
RECONNECT_DELAY = 5      # seconds

# --------------------------
# Data classes
# --------------------------
@dataclass
class MotorConfig:
    slot_id: int
    relay_pin: int

@dataclass
class DispenseRequest:
    slot_id: int
    spins: int
    device_id: str

# --------------------------
# Motor Controller
# --------------------------
class MotorController:
    def __init__(self, h, cfg: MotorConfig, rotation_pin: int, ir_pin: int, spin_min_time: float):
        self.h = h
        self.cfg = cfg
        self.rotation_pin = rotation_pin
        self.ir_pin = ir_pin
        self.spin_min_time = spin_min_time
        self.lock = threading.Lock()

        # ACTIVE-LOW relay (OFF = HIGH)
        lgpio.gpio_claim_output(self.h, cfg.relay_pin, 1)
        logger.info("Motor slot %d initialized", cfg.slot_id)

    def _relay(self, on: bool):
        lgpio.gpio_write(self.h, self.cfg.relay_pin, 0 if on else 1)

    def _wait_for_rotation(self, start_time: float) -> float:
        while lgpio.gpio_read(self.h, self.rotation_pin) == 0:
            time.sleep(0.001)

        while True:
            now = time.time()
            sensor_low = lgpio.gpio_read(self.h, self.rotation_pin) == 0
            time_ok = (now - start_time) >= self.spin_min_time

            if sensor_low and time_ok:
                return now

            time.sleep(0.001)

    def _wait_for_ir(self):
        logger.info("Waiting for IR detection")
        while lgpio.gpio_read(self.h, self.ir_pin) == 1:
            time.sleep(IR_POLL_DELAY)
        logger.info("IR detected")

    def run(self, spins: int):
        with self.lock:
            slot_start = time.time()

            for spin in range(1, spins + 1):
                logger.info("Slot %d spin %d started", self.cfg.slot_id, spin)

                spin_start = time.time()
                self._relay(True)
                time.sleep(0.15)

                spin_end = self._wait_for_rotation(spin_start)
                self._relay(False)

                rotation_time = spin_end - spin_start
                logger.info(
                    "Slot %d spin %d completed | rotation time: %.2f sec",
                    self.cfg.slot_id, spin, rotation_time
                )

                self._wait_for_ir()

            total_time = time.time() - slot_start
            logger.info(
                "Slot %d completed | total time: %.2f sec",
                self.cfg.slot_id, total_time
            )

    def cleanup(self):
        self._relay(False)

# --------------------------
# WebSocket Client
# --------------------------
class VendingWebSocketClient:
    def __init__(self, backend_url: str, machine_id: str, motor_service):
        self.backend_url = backend_url
        self.machine_id = machine_id
        self.motor_service = motor_service
        self.ws: Optional[websocket.WebSocketApp] = None
        self.is_connected = False
        self.should_reconnect = True
        self.heartbeat_thread = None
        self.reconnect_thread = None

    def on_open(self, ws):
        logger.info("WebSocket connection opened")
        self.is_connected = True
        
        # Send connect message
        connect_msg = {
            "type": "CONNECT",
            "machine_id": self.machine_id,
            "timestamp": int(time.time() * 1000),
            "data": {"status": "ready"}
        }
        ws.send(json.dumps(connect_msg))
        
        # Start heartbeat
        self.start_heartbeat()

    def on_message(self, ws, message):
        try:
            data = json.loads(message)
            msg_type = data.get("type")
            
            logger.info("Received message: %s", msg_type)
            
            if msg_type == "VEND_REQUEST":
                self.handle_vend_request(data)
            elif msg_type == "HEARTBEAT":
                logger.debug("Heartbeat response received")
            elif msg_type == "CONNECT":
                logger.info("Connection acknowledged by server")
            else:
                logger.warning("Unknown message type: %s", msg_type)
                
        except Exception as e:
            logger.error("Error processing message: %s", e)

    def on_error(self, ws, error):
        logger.error("WebSocket error: %s", error)

    def on_close(self, ws, close_status_code, close_msg):
        logger.warning("WebSocket connection closed: %s - %s", close_status_code, close_msg)
        self.is_connected = False
        self.stop_heartbeat()
        
        if self.should_reconnect:
            self.start_reconnect()

    def handle_vend_request(self, data):
        try:
            vend_data = data.get("data")
            slot_id = vend_data.get("slot_id")
            quantity = vend_data.get("quantity", 1)
            
            logger.info("Processing vend request: slot %d, quantity %d", slot_id, quantity)
            
            # Send status update
            status_msg = {
                "type": "VEND_STATUS",
                "machine_id": self.machine_id,
                "timestamp": int(time.time() * 1000),
                "data": {
                    "slot_id": slot_id,
                    "status": "processing",
                    "message": f"Starting vend for slot {slot_id}"
                }
            }
            self.ws.send(json.dumps(status_msg))
            
            # Process vend request
            for _ in range(quantity):
                self.motor_service.enqueue(
                    DispenseRequest(
                        slot_id=slot_id,
                        spins=1,
                        device_id=self.machine_id
                    )
                )
            
            # Send completion status
            status_msg = {
                "type": "VEND_STATUS",
                "machine_id": self.machine_id,
                "timestamp": int(time.time() * 1000),
                "data": {
                    "slot_id": slot_id,
                    "status": "queued",
                    "message": f"Vend request queued for slot {slot_id}"
                }
            }
            self.ws.send(json.dumps(status_msg))
            
        except Exception as e:
            logger.error("Error handling vend request: %s", e)
            
            error_msg = {
                "type": "ERROR",
                "machine_id": self.machine_id,
                "timestamp": int(time.time() * 1000),
                "data": {
                    "error": str(e),
                    "message": "Failed to process vend request"
                }
            }
            self.ws.send(json.dumps(error_msg))

    def start_heartbeat(self):
        if self.heartbeat_thread and self.heartbeat_thread.is_alive():
            return
            
        self.heartbeat_thread = threading.Thread(
            target=self.heartbeat_loop,
            daemon=True,
            name="heartbeat"
        )
        self.heartbeat_thread.start()

    def stop_heartbeat(self):
        if self.heartbeat_thread:
            self.heartbeat_thread = None

    def heartbeat_loop(self):
        while self.is_connected and self.ws:
            try:
                heartbeat_msg = {
                    "type": "HEARTBEAT",
                    "machine_id": self.machine_id,
                    "timestamp": int(time.time() * 1000),
                    "data": {"status": "alive"}
                }
                self.ws.send(json.dumps(heartbeat_msg))
                time.sleep(HEARTBEAT_INTERVAL)
            except Exception as e:
                logger.error("Heartbeat error: %s", e)
                break

    def start_reconnect(self):
        if self.reconnect_thread and self.reconnect_thread.is_alive():
            return
            
        self.reconnect_thread = threading.Thread(
            target=self.reconnect_loop,
            daemon=True,
            name="reconnect"
        )
        self.reconnect_thread.start()

    def reconnect_loop(self):
        while self.should_reconnect and not self.is_connected:
            try:
                logger.info("Attempting to reconnect in %d seconds...", RECONNECT_DELAY)
                time.sleep(RECONNECT_DELAY)
                
                if self.should_reconnect:
                    logger.info("Reconnecting to WebSocket...")
                    self.connect()
                    
            except Exception as e:
                logger.error("Reconnection error: %s", e)

    def connect(self):
        try:
            ws_url = f"{self.backend_url}/api/v1/ws/vending-raw"
            self.ws = websocket.WebSocketApp(
                ws_url,
                on_open=self.on_open,
                on_message=self.on_message,
                on_error=self.on_error,
                on_close=self.on_close
            )
            
            # Start WebSocket in separate thread
            ws_thread = threading.Thread(
                target=self.ws.run_forever,
                daemon=True,
                name="websocket"
            )
            ws_thread.start()
            
        except Exception as e:
            logger.error("Failed to connect to WebSocket: %s", e)
            raise

    def disconnect(self):
        self.should_reconnect = False
        self.stop_heartbeat()
        
        if self.ws:
            self.ws.close()

# --------------------------
# Motor Service
# --------------------------
class MotorService:
    def __init__(self, config_path: str):
        with open(config_path, "r") as f:
            cfg = json.load(f)

        self.queue = queue.Queue()
        self.stop_event = threading.Event()
        self.websocket_client = None

        self.h = lgpio.gpiochip_open(cfg.get("chip", 0))

        # Use ir_confirm_pin from config (not ir_sensor_pin)
        self.ir_pin = int(cfg.get("ir_confirm_pin", 23))
        lgpio.gpio_claim_input(self.h, self.ir_pin, lgpio.SET_PULL_UP)

        self.controllers: Dict[int, MotorController] = {}
        for m in cfg["motors"]:
            # Each motor has its own sensor_pin and min_spin_time
            sensor_pin = int(m.get("sensor_pin", 27))
            spin_min_time = m.get("min_spin_time", cfg.get("ir_high_confirm_sec", 1.0))
            
            lgpio.gpio_claim_input(self.h, sensor_pin, lgpio.SET_PULL_UP)
            lgpio.gpio_set_debounce_micros(
                self.h,
                sensor_pin,
                cfg.get("debounce_micros", DEFAULT_DEBOUNCE_US)
            )
            
            self.controllers[m["slot_id"]] = MotorController(
                self.h,
                MotorConfig(m["slot_id"], m["relay_pin"]),
                sensor_pin,
                self.ir_pin,
                spin_min_time
            )

        threading.Thread(
            target=self.dispatcher,
            daemon=True,
            name="dispatcher"
        ).start()

    def set_websocket_client(self, client):
        self.websocket_client = client

    def dispatcher(self):
        while not self.stop_event.is_set():
            try:
                req = self.queue.get(timeout=0.5)
            except queue.Empty:
                continue

            logger.info("Dispensing slot %d", req.slot_id)
            
            # Send status update
            if self.websocket_client and self.websocket_client.is_connected:
                try:
                    status_msg = {
                        "type": "VEND_STATUS",
                        "machine_id": self.websocket_client.machine_id,
                        "timestamp": int(time.time() * 1000),
                        "data": {
                            "slot_id": req.slot_id,
                            "status": "dispensing",
                            "message": f"Dispensing from slot {req.slot_id}"
                        }
                    }
                    self.websocket_client.ws.send(json.dumps(status_msg))
                except Exception as e:
                    logger.error("Failed to send status update: %s", e)
            
            self.controllers[req.slot_id].run(req.spins)
            
            # Send completion status
            if self.websocket_client and self.websocket_client.is_connected:
                try:
                    status_msg = {
                        "type": "VEND_STATUS",
                        "machine_id": self.websocket_client.machine_id,
                        "timestamp": int(time.time() * 1000),
                        "data": {
                            "slot_id": req.slot_id,
                            "status": "completed",
                            "message": f"Dispensing completed for slot {req.slot_id}"
                        }
                    }
                    self.websocket_client.ws.send(json.dumps(status_msg))
                except Exception as e:
                    logger.error("Failed to send completion status: %s", e)
            
            self.queue.task_done()

    def enqueue(self, req: DispenseRequest):
        self.queue.put(req)

    def shutdown(self):
        self.stop_event.set()
        time.sleep(0.2)
        for c in self.controllers.values():
            c.cleanup()
        lgpio.gpiochip_close(self.h)

# --------------------------
# Runner
# --------------------------
def run_websocket_service():
    # Configuration
    config_path = "/home/suja/vm/hardcode/backup/config.json"
    
    # Load configuration
    with open(config_path, "r") as f:
        cfg = json.load(f)
    
    # Get WebSocket configuration from config.json structure
    server_cfg = cfg.get("server", {})
    network_cfg = cfg.get("network", {})
    
    backend_host = server_cfg.get("host", "192.168.1.100")
    backend_port = server_cfg.get("port", 8080)
    machine_id = server_cfg.get("device_id", "vm_pi_001")
    
    # Override defaults with network config if present
    heartbeat_interval = network_cfg.get("heartbeat_interval", 30)
    reconnect_delay = network_cfg.get("retry_interval", 5)
    
    backend_url = f"ws://{backend_host}:{backend_port}"
    
    logger.info("Starting WebSocket service with config:")
    logger.info("Backend URL: %s", backend_url)
    logger.info("Machine ID: %s", machine_id)
    logger.info("Heartbeat Interval: %d seconds", heartbeat_interval)
    
    # Initialize motor service
    service = MotorService(config_path)
    
    # Initialize WebSocket client
    ws_client = VendingWebSocketClient(backend_url, machine_id, service)
    service.set_websocket_client(ws_client)
    
    def shutdown_handler(*_):
        logger.info("Shutting down...")
        ws_client.disconnect()
        service.shutdown()

    signal.signal(signal.SIGINT, shutdown_handler)
    signal.signal(signal.SIGTERM, shutdown_handler)

    try:
        # Connect to WebSocket
        ws_client.connect()
        
        # Keep main thread alive
        while ws_client.should_reconnect:
            time.sleep(1)
            
    except KeyboardInterrupt:
        logger.info("Interrupted by user")
    finally:
        shutdown_handler()

if __name__ == "__main__":
    run_websocket_service()
