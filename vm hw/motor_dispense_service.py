#!/usr/bin/env python3
"""
motor_dispense_service.py

- Sequential dispensing (ONE motor at a time)
- Multi-slot dispense in ONE curl
- After EACH VALID spin → wait for IR HIGH confirmation
- IR pin is COMMON for all slots
- Enforces MINIMUM spin duration with retry logic
"""

from __future__ import annotations

import os, json, time, queue, signal, threading, logging
from dataclasses import dataclass
from http.server import ThreadingHTTPServer, BaseHTTPRequestHandler
from typing import Dict, List

import lgpio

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

    def enqueue(self, reqs: List[DispenseRequest]):
        for r in reqs:
            self.queue.put(r)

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

        body = json.loads(self.rfile.read(int(self.headers["Content-Length"])))
        if isinstance(body, dict):
            body = [body]

        reqs = [
            DispenseRequest(
                int(b["slot_id"]),
                float(b["no_of_rotation"]),
                b["device_id"]
            )
            for b in body
        ]

        self.svc.enqueue(reqs)
        self.send_response(202)
        self.end_headers()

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
