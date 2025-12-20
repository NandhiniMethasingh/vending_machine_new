#!/usr/bin/env python3

from __future__ import annotations   # MUST be at top

import os
os.chdir("/tmp")  # Fix lgpio FIFO creation error when working directory has spaces

import json
import logging
import queue
import signal
import sys
import threading
import time
from dataclasses import dataclass
from http import HTTPStatus
from http.server import ThreadingHTTPServer, BaseHTTPRequestHandler
from typing import Dict, Optional, Any, Tuple

# Attempt to import lgpio
try:
    import lgpio
except Exception as e:
    raise RuntimeError("lgpio import failed. Make sure lgpio is installed on your Pi.") from e

# --------------------------
# Logging
# --------------------------
logging.basicConfig(
    level=logging.INFO,
    format="%(asctime)s %(levelname)-8s %(threadName)s %(message)s"
)
logger = logging.getLogger("motor_service")

# --------------------------
# Config & defaults
# --------------------------
SCRIPT_DIR = os.path.dirname(os.path.realpath(__file__))
CONFIG_PATH = os.path.join(SCRIPT_DIR, "config.json")
DEFAULT_DEBOUNCE_US = 5000  # 5ms

# --------------------------
# Data classes
# --------------------------
@dataclass
class MotorConfig:
    slot_id: int
    name: str
    relay_pin: int
    sensor_pin: int
    relay_active_level: int = 1

@dataclass
class DispenseRequest:
    slot_id: int
    no_of_rotation: float
    device_id: str
    request_id: str | None = None

# --------------------------
# Motor controller
# --------------------------
class MotorController:
    def __init__(self, chip: int, cfg: MotorConfig, debounce_micros: int):
        self.chip = chip
        self.cfg = cfg
        self.debounce_micros = debounce_micros
        self._h = lgpio.gpiochip_open(self.chip)
        self._lock = threading.Lock()

        # Claim pins
        lgpio.gpio_claim_output(self._h, self.cfg.relay_pin, 0)
        lgpio.gpio_claim_input(self._h, self.cfg.sensor_pin, lgpio.SET_PULL_UP)
        lgpio.gpio_set_debounce_micros(self._h, self.cfg.sensor_pin, self.debounce_micros)

        logger.info("Motor %s (slot %d) initialized: relay=%d sensor=%d",
                    self.cfg.name, self.cfg.slot_id, self.cfg.relay_pin, self.cfg.sensor_pin)

    def _set_relay(self, on: bool):
        level = self.cfg.relay_active_level if on else (0 if self.cfg.relay_active_level == 1 else 1)
        lgpio.gpio_write(self._h, self.cfg.relay_pin, level)

    def _wait_for_spin_low(self, timeout: Optional[float] = None) -> bool:
        start_t = time.time()

        # Wait for idle HIGH
        while lgpio.gpio_read(self._h, self.cfg.sensor_pin) == 0:
            if timeout and (time.time() - start_t) > timeout:
                return False
            time.sleep(0.001)

        # Wait for falling edge LOW
        while lgpio.gpio_read(self._h, self.cfg.sensor_pin) == 1:
            if timeout and (time.time() - start_t) > timeout:
                return False
            time.sleep(0.001)

        return True

    def run_spins(self, target_spins: int, per_spin_timeout: Optional[float] = 5.0) -> Tuple[bool, list]:
        if target_spins <= 0:
            return True, []

        with self._lock:
            logger.info("Starting motor %s (slot %d) for %d spins",
                        self.cfg.name, self.cfg.slot_id, target_spins)
            spin_times = []

            try:
                self._set_relay(True)
                time.sleep(0.15)

                for i in range(target_spins):
                    t0 = time.time()
                    ok = self._wait_for_spin_low(timeout=per_spin_timeout)
                    t1 = time.time()

                    if not ok:
                        logger.error("Timeout waiting for spin %d on motor %s",
                                     i + 1, self.cfg.name)
                        self._set_relay(False)
                        return False, spin_times

                    spin_times.append(t1 - t0)
                    logger.info("Motor %s: detected spin %d (%.3f s)",
                                self.cfg.name, i + 1, t1 - t0)

                self._set_relay(False)
                logger.info("Motor %s completed %d spins", self.cfg.name, target_spins)
                return True, spin_times

            except Exception as e:
                logger.exception("Exception while running motor %s: %s", self.cfg.name, e)
                try:
                    self._set_relay(False)
                except Exception:
                    pass
                return False, spin_times

    def cleanup(self):
        try: self._set_relay(False)
        except: pass
        try: lgpio.gpiochip_close(self._h)
        except: pass
        logger.info("Motor %s cleaned up", self.cfg.name)

# --------------------------
# Main service
# --------------------------
class MotorService:
    def __init__(self, config_path: str):
        self.config_path = config_path
        self._load_config()

        self.job_queue: "queue.Queue[DispenseRequest]" = queue.Queue()
        self._workers: Dict[int, threading.Thread] = {}
        self._controllers: Dict[int, MotorController] = {}
        self._stop_event = threading.Event()

        for mcfg in self.motors_cfg:
            mc = MotorController(self.chip, mcfg, self.debounce_micros)
            self._controllers[mcfg.slot_id] = mc

            t = threading.Thread(target=self._motor_worker,
                                 args=(mcfg.slot_id,),
                                 name=f"worker-slot-{mcfg.slot_id}", daemon=True)
            self._workers[mcfg.slot_id] = t
            t.start()

            logger.info("Started worker thread for slot %d", mcfg.slot_id)

    def _load_config(self):
        if not os.path.exists(self.config_path):
            raise FileNotFoundError(f"Config file not found: {self.config_path}")

        with open(self.config_path, "r") as f:
            cfg = json.load(f)

        self.chip = cfg.get("chip", 0)
        self.debounce_micros = cfg.get("debounce_micros", DEFAULT_DEBOUNCE_US)

        motors_raw = cfg.get("motors", [])
        if not motors_raw:
            raise ValueError("No motors configured in config.json")

        self.motors_cfg = []
        for m in motors_raw:
            mc = MotorConfig(
                slot_id=int(m["slot_id"]),
                name=m.get("name", f"motor_{m['slot_id']}"),
                relay_pin=int(m["relay_pin"]),
                sensor_pin=int(m["sensor_pin"]),
                relay_active_level=int(m.get("relay_active_level", 1))
            )
            self.motors_cfg.append(mc)

        server_cfg = cfg.get("server", {})
        self.server_host = server_cfg.get("host", "0.0.0.0")
        self.server_port = int(server_cfg.get("port", 8080))

        logger.info("Config loaded: %d motors, chip=%s, debounce=%dus",
                    len(self.motors_cfg), self.chip, self.debounce_micros)

    def enqueue_request(self, req: DispenseRequest):
        logger.info("Enqueuing request: slot=%d rotations=%s device=%s",
                    req.slot_id, req.no_of_rotation, req.device_id)
        self.job_queue.put(req)

    def _motor_worker(self, slot_id: int):
        controller = self._controllers.get(slot_id)
        if controller is None:
            logger.error("No controller for slot %d", slot_id)
            return

        while not self._stop_event.is_set():
            try:
                req: DispenseRequest = self.job_queue.get(timeout=0.5)
            except queue.Empty:
                continue

            if req.slot_id != slot_id:
                self.job_queue.put(req)
                time.sleep(0.1)
                continue

            spins = max(0, int(round(req.no_of_rotation)))
            logger.info("Worker for slot %d got job: %s -> executing %d spins",
                        slot_id, req, spins)

            success, spin_times = controller.run_spins(spins)

            if success:
                logger.info("Job for slot %d completed successfully. spin_times=%s",
                            slot_id, spin_times)
            else:
                logger.error("Job for slot %d failed. partial spin_times=%s",
                             slot_id, spin_times)

            self.job_queue.task_done()

    def shutdown(self):
        logger.info("Shutting down MotorService...")
        self._stop_event.set()
        time.sleep(0.3)

        for c in self._controllers.values():
            try: c.cleanup()
            except: pass

        logger.info("MotorService shutdown complete.")

# --------------------------
# HTTP Handler
# --------------------------
class DispenseHandler(BaseHTTPRequestHandler):
    service: Optional[MotorService] = None

    def _send_json(self, code: int, obj: Any):
        body = json.dumps(obj).encode("utf-8")
        self.send_response(code)
        self.send_header("Content-Type", "application/json")
        self.send_header("Content-Length", str(len(body)))
        self.end_headers()
        self.wfile.write(body)

    def do_POST(self):
        if self.path != "/dispense":
            self._send_json(HTTPStatus.NOT_FOUND, {"error": "Not found"})
            return

        content_length = int(self.headers.get("Content-Length", "0"))
        if content_length <= 0:
            self._send_json(HTTPStatus.BAD_REQUEST, {"error": "Empty body"})
            return

        body = self.rfile.read(content_length)
        try:
            data = json.loads(body)
        except Exception:
            self._send_json(HTTPStatus.BAD_REQUEST, {"error": "Invalid JSON"})
            return

        for field in ("slot_id", "no_of_rotation", "device_id"):
            if field not in data:
                self._send_json(HTTPStatus.BAD_REQUEST, {"error": f"Missing field: {field}"})
                return

        try:
            slot_id = int(data["slot_id"])
            no_of_rotation = float(data["no_of_rotation"])
            device_id = str(data["device_id"])
        except Exception:
            self._send_json(HTTPStatus.BAD_REQUEST, {"error": "Invalid field types"})
            return

        svc = self.__class__.service
        if svc is None:
            self._send_json(HTTPStatus.INTERNAL_SERVER_ERROR, {"error": "Service not available"})
            return

        if slot_id not in svc._controllers:
            self._send_json(HTTPStatus.BAD_REQUEST, {"error": f"Unknown slot_id: {slot_id}"})
            return

        req = DispenseRequest(slot_id, no_of_rotation, device_id)
        svc.enqueue_request(req)

        logger.info("Accepted dispense request: %s", req)

        self._send_json(HTTPStatus.ACCEPTED,
                        {"status": "enqueued",
                         "slot_id": slot_id,
                         "requested_spins": int(round(no_of_rotation))})

    def log_message(self, format, *args):
        logger.info("%s - - %s", self.client_address[0], format % args)

# --------------------------
# Runner
# --------------------------
def run_server(config_path: str):
    svc = MotorService(config_path)
    DispenseHandler.service = svc

    server_address = (svc.server_host, svc.server_port)
    httpd = ThreadingHTTPServer(server_address, DispenseHandler)

    logger.info("HTTP server listening on %s:%d (POST /dispense)",
                svc.server_host, svc.server_port)

    def _sig_handler(signum, frame):
        logger.info("Signal %s received, shutting down...", signum)
        threading.Thread(target=_stop_server, args=(httpd, svc), daemon=True).start()

    def _stop_server(server, service):
        try: server.shutdown()
        except: pass
        service.shutdown()

    signal.signal(signal.SIGINT, _sig_handler)
    signal.signal(signal.SIGTERM, _sig_handler)

    try:
        httpd.serve_forever()
    except KeyboardInterrupt:
        logger.info("Keyboard interrupt, shutting down.")
    finally:
        try: httpd.server_close()
        except: pass
        svc.shutdown()


if __name__ == "__main__":
    try:
        run_server(CONFIG_PATH)
    except Exception as e:
        logger.exception("Fatal error starting service: %s", e)
        sys.exit(1)
pin allocation