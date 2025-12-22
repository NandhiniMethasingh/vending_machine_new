#!/usr/bin/env python3
from __future__ import annotations
import os
import json
import time
import hmac
import hashlib
import threading
import signal
import sys
import logging
from typing import Dict, Any, Optional

import requests

# GPIO
import lgpio

# -----------------------------
# PATHS
# -----------------------------
BASE_DIR = os.path.dirname(os.path.abspath(__file__))
DEVICE_FILE = os.path.join(BASE_DIR, "device.json")   # immutable
CONFIG_FILE = os.path.join(BASE_DIR, "config.json")   # server-managed

# -----------------------------
# BACKEND CONFIG
# -----------------------------
BACKEND_BASE_URL = "https://gateway/api/v1/device"
CONFIG_POLL_INTERVAL = 10     # seconds
JOB_POLL_INTERVAL = 1         # seconds

# -----------------------------
# LOGGING
# -----------------------------
logging.basicConfig(
    level=logging.INFO,
    format="%(asctime)s %(levelname)-8s %(threadName)s %(message)s"
)
logger = logging.getLogger("vending-pi")

# -----------------------------
# SECURITY
# -----------------------------
def sign_payload(secret: str, payload: dict) -> str:
    body = json.dumps(payload, separators=(",", ":"), sort_keys=True)
    return hmac.new(
        secret.encode(),
        body.encode(),
        hashlib.sha256
    ).hexdigest()

# -----------------------------
# MOTOR CONTROLLER
# -----------------------------
class MotorController:
    def __init__(self, chip: int, motor_cfg: dict, debounce_us: int):
        self.cfg = motor_cfg
        self.lock = threading.Lock()

        self.handle = lgpio.gpiochip_open(chip)

        lgpio.gpio_claim_output(
            self.handle,
            self.cfg["relay_pin"],
            0
        )
        lgpio.gpio_claim_input(
            self.handle,
            self.cfg["sensor_pin"],
            lgpio.SET_PULL_UP
        )
        lgpio.gpio_set_debounce_micros(
            self.handle,
            self.cfg["sensor_pin"],
            debounce_us
        )

        logger.info(
            "Motor initialized | slot=%s relay=%s sensor=%s",
            self.cfg["slot_id"],
            self.cfg["relay_pin"],
            self.cfg["sensor_pin"]
        )

    def run_spins(self, spins: int) -> int:
        if spins <= 0:
            return 0

        completed = 0

        with self.lock:
            lgpio.gpio_write(self.handle, self.cfg["relay_pin"], 1)
            time.sleep(0.15)

            try:
                while completed < spins:
                    # wait for LOW pulse
                    while lgpio.gpio_read(self.handle, self.cfg["sensor_pin"]) == 1:
                        time.sleep(0.001)

                    completed += 1
                    logger.info(
                        "Slot %s spin detected (%d/%d)",
                        self.cfg["slot_id"],
                        completed,
                        spins
                    )

                    # wait for return to HIGH
                    while lgpio.gpio_read(self.handle, self.cfg["sensor_pin"]) == 0:
                        time.sleep(0.001)

            finally:
                lgpio.gpio_write(self.handle, self.cfg["relay_pin"], 0)

        return completed

    def cleanup(self):
        try:
            lgpio.gpio_write(self.handle, self.cfg["relay_pin"], 0)
            lgpio.gpiochip_close(self.handle)
        except Exception:
            pass

# -----------------------------
# BACKEND CLIENT
# -----------------------------
class BackendClient:
    def __init__(self, device_id: str, device_secret: str):
        self.device_id = device_id
        self.device_secret = device_secret

    def _headers(self, payload: dict) -> dict:
        return {
            "X-DEVICE-ID": self.device_id,
            "X-DEVICE-SIGNATURE": sign_payload(self.device_secret, payload),
            "Content-Type": "application/json"
        }

    def fetch_config(self, version: int):
        payload = {"version": version}
        return requests.post(
            f"{BACKEND_BASE_URL}/config",
            json=payload,
            headers=self._headers(payload),
            timeout=5
        )

    def fetch_job(self):
        payload = {}
        return requests.post(
            f"{BACKEND_BASE_URL}/job",
            json=payload,
            headers=self._headers(payload),
            timeout=10
        )

    def report_result(self, result: dict):
        return requests.post(
            f"{BACKEND_BASE_URL}/report",
            json=result,
            headers=self._headers(result),
            timeout=5
        )

# -----------------------------
# CONFIG MANAGEMENT
# -----------------------------
class ConfigManager:
    def __init__(self, path: str):
        self.path = path

    def load(self) -> tuple[Optional[dict], int]:
        if not os.path.exists(self.path):
            return None, 0
        with open(self.path, "r") as f:
            cfg = json.load(f)
        return cfg, cfg.get("version", 0)

    def save(self, cfg: dict):
        with open(self.path, "w") as f:
            json.dump(cfg, f, indent=2)

# -----------------------------
# MAIN SERVICE
# -----------------------------
class VendingMachineService:
    def __init__(self):
        self.stop_event = threading.Event()

        # Device identity
        if not os.path.exists(DEVICE_FILE):
            raise RuntimeError("device.json missing")

        with open(DEVICE_FILE) as f:
            device = json.load(f)

        self.device_id = device["device_id"]
        self.client = BackendClient(
            device["device_id"],
            device["device_secret"]
        )

        self.config_mgr = ConfigManager(CONFIG_FILE)
        self.config, self.version = self.config_mgr.load()

        self.controllers: Dict[int, MotorController] = {}

        if self.config:
            self.apply_config(self.config)

    def apply_config(self, cfg: dict):
        logger.info("Applying config version %s", cfg.get("version"))

        for c in self.controllers.values():
            c.cleanup()

        self.controllers.clear()

        chip = cfg.get("chip", 0)
        debounce = cfg.get("debounce_micros", 5000)

        for m in cfg["motors"]:
            self.controllers[m["slot_id"]] = MotorController(
                chip, m, debounce
            )

    def config_sync_loop(self):
        while not self.stop_event.is_set():
            try:
                r = self.client.fetch_config(self.version)
                if r.status_code == 200:
                    new_cfg = r.json()
                    self.config_mgr.save(new_cfg)
                    self.apply_config(new_cfg)
                    self.version = new_cfg["version"]
                    logger.info("Config updated to version %s", self.version)
            except Exception as e:
                logger.warning("Config sync failed: %s", e)

            time.sleep(CONFIG_POLL_INTERVAL)

    def job_loop(self):
        while not self.stop_event.is_set():
            try:
                r = self.client.fetch_job()
                if r.status_code == 200:
                    job = r.json()

                    slot = job["slot_id"]
                    spins = job["spins"]
                    job_id = job["job_id"]

                    ctrl = self.controllers.get(slot)
                    if not ctrl:
                        raise RuntimeError("Invalid slot")

                    completed = ctrl.run_spins(spins)

                    self.client.report_result({
                        "job_id": job_id,
                        "completed_spins": completed,
                        "status": "SUCCESS" if completed == spins else "PARTIAL"
                    })

            except Exception as e:
                logger.warning("Job execution error: %s", e)

            time.sleep(JOB_POLL_INTERVAL)

    def start(self):
        threading.Thread(
            target=self.config_sync_loop,
            name="config-sync",
            daemon=True
        ).start()

        threading.Thread(
            target=self.job_loop,
            name="job-poll",
            daemon=True
        ).start()

    def shutdown(self):
        logger.info("Shutting down vending service...")
        self.stop_event.set()
        for c in self.controllers.values():
            c.cleanup()

# -----------------------------
# ENTRY POINT
# -----------------------------
def main():
    service = VendingMachineService()
    service.start()

    def handle_signal(sig, frame):
        service.shutdown()
        sys.exit(0)

    signal.signal(signal.SIGINT, handle_signal)
    signal.signal(signal.SIGTERM, handle_signal)

    while True:
        time.sleep(60)

if __name__ == "__main__":
    main()
