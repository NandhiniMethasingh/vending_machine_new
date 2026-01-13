#!/usr/bin/env python3
"""
motor_dispense_service.py

- Sequential dispensing (ONE motor at a time)
- Multi-slot dispense in ONE curl
- After EACH VALID spin → wait for IR HIGH confirmation
- IR pin is COMMON for all slots
- Enforces MINIMUM spin duration with retry logic
"""
# sample curl command:
# curl -X POST http://127.0.0.1:8080/dispense \
# -H "Content-Type: application/json" \
# -d '[{"slot_id":1,"no_of_rotation":2,"device_id":"pi4"},{"slot_id":2,"no_of_rotation":2,"device_id":"pi4"}]'

from __future__ import annotations

import os, json, time, queue, signal, threading, logging
import requests
from dataclasses import dataclass
from http.server import ThreadingHTTPServer, BaseHTTPRequestHandler
from typing import Dict, List

import lgpio
from device_auth import DeviceAuth

# ---------------- Logging ----------------
logging.basicConfig(
    level=logging.INFO,
    format="%(asctime)s %(levelname)-8s %(threadName)s %(message)s"
)
log = logging.getLogger("motor")

# ---------------- Defaults ----------------
DEFAULT_MIN_SPIN = 0.25
DEFAULT_DEBOUNCE = 5000
MAX_INVALID_SPINS = 10

# ---------------- Data ----------------
@dataclass
class MotorConfig:
    slot_id: int
    name: str
    relay_pin: int
    sensor_pin: int
    relay_active_level: int
    min_spin_time: float

@dataclass
class DispenseRequest:
    slot_id: int
    no_of_rotation: float
    device_id: str
    auth_token: str = None

# ---------------- IR CONFIRM ----------------
class IRConfirm:
    def __init__(self, chip: int, pin: int, high_sec: float):
        self.high_sec = high_sec
        self.h = lgpio.gpiochip_open(chip)
        lgpio.gpio_claim_input(self.h, pin, lgpio.SET_PULL_DOWN)
        self.pin = pin

    def wait_confirm(self, timeout=5.0) -> bool:
        log.info("Waiting IR HIGH (%.1fs)", self.high_sec)
        start = time.time()
        high_start = None

        while time.time() - start < timeout:
            if lgpio.gpio_read(self.h, self.pin) == 1:
                if high_start is None:
                    high_start = time.time()
                elif time.time() - high_start >= self.high_sec:
                    log.info("IR CONFIRMED")
                    return True
            else:
                high_start = None
            time.sleep(0.01)

        log.warning("IR CONFIRM TIMEOUT")
        return False

    def close(self):
        lgpio.gpiochip_close(self.h)

# ---------------- Motor ----------------
class MotorController:
    def __init__(self, chip: int, cfg: MotorConfig, debounce_us: int):
        self.cfg = cfg
        self.h = lgpio.gpiochip_open(chip)

        inactive = 1 - cfg.relay_active_level
        lgpio.gpio_claim_output(self.h, cfg.relay_pin, inactive)
        lgpio.gpio_claim_input(self.h, cfg.sensor_pin, lgpio.SET_PULL_UP)
        lgpio.gpio_set_debounce_micros(self.h, cfg.sensor_pin, debounce_us)

        log.info(
            "Motor %s ready | min_spin=%.3fs",
            cfg.name, cfg.min_spin_time
        )

    def _relay(self, on: bool):
        lgpio.gpio_write(
            self.h,
            self.cfg.relay_pin,
            self.cfg.relay_active_level if on else (1 - self.cfg.relay_active_level)
        )

    def _wait_spin(self, timeout=5.0) -> float | None:
        start = time.time()

        while lgpio.gpio_read(self.h, self.cfg.sensor_pin) == 1:
            if time.time() - start > timeout:
                return None
            time.sleep(0.001)

        while lgpio.gpio_read(self.h, self.cfg.sensor_pin) == 0:
            if time.time() - start > timeout:
                return None
            time.sleep(0.001)

        return time.time() - start

    def run_with_ir(self, target_spins: int, ir: IRConfirm) -> bool:
        log.info("Motor %s → target=%d spins", self.cfg.name, target_spins)

        self._relay(True)
        time.sleep(0.15)

        valid_spins = 0
        invalid_spins = 0

        while valid_spins < target_spins:
            dur = self._wait_spin()

            if dur is None:
                log.error("Motor %s SENSOR TIMEOUT", self.cfg.name)
                self._relay(False)
                return False

            if dur < self.cfg.min_spin_time:
                invalid_spins += 1
                log.warning(
                    "Motor %s INVALID spin %.3fs (< %.3fs) retry %d",
                    self.cfg.name, dur, self.cfg.min_spin_time, invalid_spins
                )

                if invalid_spins >= MAX_INVALID_SPINS:
                    log.error("Motor %s TOO MANY INVALID SPINS", self.cfg.name)
                    self._relay(False)
                    return False

                continue  # retry spin (motor keeps running)

            # -------- VALID SPIN --------
            valid_spins += 1
            log.info(
                "Motor %s VALID spin %d/%d (%.3fs)",
                self.cfg.name, valid_spins, target_spins, dur
            )

            self._relay(False)

            if not ir.wait_confirm():
                log.warning("Dispense STOPPED (IR not detected)")
                return False

            if valid_spins < target_spins:
                self._relay(True)
                time.sleep(0.1)

        self._relay(False)
        log.info("Motor %s DONE", self.cfg.name)
        return True

    def close(self):
        self._relay(False)
        lgpio.gpiochip_close(self.h)

# ---------------- Service ----------------
class MotorService:
    def __init__(self, cfg_path: str):
        with open(cfg_path) as f:
            cfg = json.load(f)

        self.chip = cfg.get("chip", 0)
        self.ir = IRConfirm(
            self.chip,
            cfg["ir_confirm_pin"],
            cfg["ir_high_confirm_sec"]
        )

        self.controllers: Dict[int, MotorController] = {}
        for m in cfg["motors"]:
            mc = MotorConfig(
                int(m["slot_id"]),
                m.get("name", "motor"),
                int(m["relay_pin"]),
                int(m["sensor_pin"]),
                int(m.get("relay_active_level", 0)),
                float(m.get("min_spin_time", DEFAULT_MIN_SPIN))
            )
            self.controllers[mc.slot_id] = MotorController(
                self.chip, mc, cfg.get("debounce_micros", DEFAULT_DEBOUNCE)
            )

        self.queue = queue.Queue()
        self.stop = threading.Event()
        threading.Thread(target=self._worker, daemon=True).start()

        self.host = cfg["server"]["host"]
        self.port = cfg["server"]["port"]
        
        # Initialize device authentication
        self.device_auth = DeviceAuth(cfg_path)
        self.device_id = cfg["server"]["device_id"]
        
        # Start device registration and heartbeat
        self._initialize_device()

    def enqueue(self, reqs: List[DispenseRequest]):
        for r in reqs:
            self.queue.put(r)
    
    def _initialize_device(self):
        """Initialize device connection to server"""
        log.info("Initializing device connection...")
        
        # Wait for network connectivity
        max_wait = 60
        for i in range(max_wait):
            if self.device_auth.test_connectivity():
                break
            if i % 10 == 0:
                log.info("Waiting for server connectivity...")
            time.sleep(1)
        
        # Register/authenticate device
        if self.device_auth.authenticate_device():
            self.device_auth.start_heartbeat()
            log.info("Device successfully connected to server")
        else:
            log.warning("Failed to connect to server, will retry...")
            # Retry connection in background
            threading.Thread(target=self._retry_connection, daemon=True).start()
    
    def _retry_connection(self):
        """Retry connection to server"""
        retry_interval = self.device_auth.network_config["retry_interval"]
        
        while not self.stop.is_set():
            if not self.device_auth.is_connected:
                log.info("Retrying server connection...")
                if self.device_auth.authenticate_device():
                    self.device_auth.start_heartbeat()
                    log.info("Device reconnected to server")
                    break
            
            self.stop.wait(retry_interval)

    def _worker(self):
        while not self.stop.is_set():
            try:
                r = self.queue.get(timeout=0.5)
            except queue.Empty:
                continue

            ctrl = self.controllers.get(r.slot_id)
            if ctrl:
                ctrl.run_with_ir(int(round(r.no_of_rotation)), self.ir)

            self.queue.task_done()

    def shutdown(self):
        self.stop.set()
        if hasattr(self, 'device_auth'):
            self.device_auth.stop_heartbeat_thread()
        self.ir.close()
        for c in self.controllers.values():
            c.close()

# ---------------- HTTP ----------------
class Handler(BaseHTTPRequestHandler):
    svc: MotorService = None

    def do_POST(self):
        if self.path != "/dispense":
            self.send_response(404)
            self.end_headers()
            return

        # Validate JWT token
        if not self._validate_auth():
            self.send_response(401)
            self.end_headers()
            return

        try:
            body = json.loads(self.rfile.read(int(self.headers["Content-Length"])))
            if isinstance(body, dict):
                body = [body]

            reqs = [
                DispenseRequest(
                    int(b["slot_id"]),
                    float(b["no_of_rotation"]),
                    b["device_id"],
                    b.get("auth_token")
                )
                for b in body
            ]

            self.svc.enqueue(reqs)
            self.send_response(202)
            self.end_headers()
            
        except Exception as e:
            log.error(f"Error processing dispense request: {e}")
            self.send_response(400)
            self.end_headers()
    
    def _validate_auth(self) -> bool:
        """Validate JWT token from request"""
        auth_header = self.headers.get("Authorization")
        device_id_header = self.headers.get("X-Device-ID")
        
        if not auth_header or not auth_header.startswith("Bearer "):
            log.warning("Missing or invalid Authorization header")
            return False
        
        if not device_id_header or device_id_header != self.svc.device_id:
            log.warning(f"Invalid device ID: {device_id_header}")
            return False
        
        token = auth_header[7:]  # Remove 'Bearer ' prefix
        
        # For now, just check if token matches our stored token
        # In production, you'd validate the JWT signature and expiration
        if token == self.svc.device_auth.jwt_token:
            return True
        
        log.warning("Invalid JWT token")
        return False

    def log_message(self, *_):
        pass

# ---------------- Runner ----------------
def main():
    svc = MotorService("config.json")
    Handler.svc = svc
    server = ThreadingHTTPServer((svc.host, svc.port), Handler)

    def stop(*_):
        server.shutdown()
        svc.shutdown()

    signal.signal(signal.SIGINT, stop)
    signal.signal(signal.SIGTERM, stop)

    log.info("Service running on %s:%d", svc.host, svc.port)
    server.serve_forever()

if __name__ == "__main__":
    main()
