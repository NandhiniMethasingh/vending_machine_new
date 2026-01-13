#!/usr/bin/env python3
"""
dispense_api.py - Motor control and API server with authentication

Handles device authentication, JWT token management, motor dispensing,
and HTTP API for vending commands.
"""

import os
import json
import time
import queue
import signal
import threading
import logging
import requests
from dataclasses import dataclass
from http.server import ThreadingHTTPServer, BaseHTTPRequestHandler
from typing import Dict, List, Optional

import lgpio

# ---------------- Logging ----------------
logging.basicConfig(
    level=logging.INFO,
    format="%(asctime)s %(levelname)-8s %(threadName)s %(message)s"
)
log = logging.getLogger("dispense_api")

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

# ---------------- Device Authentication ----------------
class DeviceAuth:
    def __init__(self, config: Dict):
        self.server_host = config["server"]["host"]
        self.server_port = config["server"]["port"]
        self.device_id = config["server"]["device_id"]
        self.initial_token = config["auth"]["initial_token"]
        self.token_file = config["auth"]["token_file"]
        
        self.api_endpoints = config["server"]["api_endpoints"]
        self.network_config = config["network"]
        
        self.jwt_token: Optional[str] = None
        self.is_connected = False
        self.stop_heartbeat = threading.Event()
        self.heartbeat_thread = None
        
        # Load existing token if available
        self._load_token()
    
    def _load_token(self):
        """Load JWT token from file if exists"""
        if os.path.exists(self.token_file):
            try:
                with open(self.token_file, 'r') as f:
                    token_data = json.load(f)
                    self.jwt_token = token_data.get("jwt_token")
                    log.info("Loaded existing JWT token")
            except Exception as e:
                log.error(f"Failed to load token: {e}")
    
    def _save_token(self):
        """Save JWT token to file"""
        try:
            with open(self.token_file, 'w') as f:
                json.dump({"jwt_token": self.jwt_token}, f)
            log.info("Saved JWT token to file")
        except Exception as e:
            log.error(f"Failed to save token: {e}")
    
    def _make_request(self, endpoint: str, data: Dict, headers: Optional[Dict] = None) -> Optional[Dict]:
        """Make HTTP request to server"""
        url = f"http://{self.server_host}:{self.server_port}{endpoint}"
        
        default_headers = {"Content-Type": "application/json"}
        if headers:
            default_headers.update(headers)
        
        try:
            response = requests.post(
                url, 
                json=data, 
                headers=default_headers,
                timeout=self.network_config["connection_timeout"]
            )
            
            if response.status_code == 200:
                return response.json()
            else:
                log.error(f"Request failed: {response.status_code} - {response.text}")
                return None
                
        except requests.exceptions.RequestException as e:
            log.error(f"Network error: {e}")
            return None
    
    def register_device(self) -> bool:
        """Register device with server and get JWT token"""
        log.info("Registering device with server...")
        
        data = {
            "device_id": self.device_id,
            "initial_token": self.initial_token,
            "device_type": "vending_machine"
        }
        
        response = self._make_request(self.api_endpoints["register"], data)
        
        if response and "jwt_token" in response:
            self.jwt_token = response["jwt_token"]
            self._save_token()
            self.is_connected = True
            log.info("Device registration successful")
            return True
        else:
            log.error("Device registration failed")
            return False
    
    def authenticate_device(self) -> bool:
        """Authenticate using existing JWT token"""
        if not self.jwt_token:
            return self.register_device()
        
        log.info("Authenticating with existing token...")
        
        data = {
            "device_id": self.device_id
        }
        
        headers = {"Authorization": f"Bearer {self.jwt_token}"}
        response = self._make_request(self.api_endpoints["authenticate"], data, headers)
        
        if response and response.get("valid"):
            self.is_connected = True
            log.info("Authentication successful")
            return True
        else:
            log.warning("Token invalid, re-registering...")
            return self.register_device()
    
    def get_auth_headers(self) -> Dict[str, str]:
        """Get authorization headers for API calls"""
        if not self.jwt_token:
            raise ValueError("No JWT token available")
        
        return {
            "Authorization": f"Bearer {self.jwt_token}",
            "Content-Type": "application/json",
            "X-Device-ID": self.device_id
        }
    
    def start_heartbeat(self):
        """Start heartbeat thread"""
        if self.heartbeat_thread and self.heartbeat_thread.is_alive():
            return
        
        self.stop_heartbeat.clear()
        self.heartbeat_thread = threading.Thread(target=self._heartbeat_worker, daemon=True)
        self.heartbeat_thread.start()
        log.info("Heartbeat thread started")
    
    def stop_heartbeat_thread(self):
        """Stop heartbeat thread"""
        self.stop_heartbeat.set()
        if self.heartbeat_thread:
            self.heartbeat_thread.join(timeout=5)
        log.info("Heartbeat thread stopped")
    
    def _heartbeat_worker(self):
        """Heartbeat worker thread"""
        while not self.stop_heartbeat.is_set():
            try:
                if self.is_connected and self.jwt_token:
                    data = {"device_id": self.device_id, "status": "online"}
                    headers = {"Authorization": f"Bearer {self.jwt_token}"}
                    
                    response = self._make_request(self.api_endpoints["heartbeat"], data, headers)
                    
                    if not response:
                        log.warning("Heartbeat failed, marking as disconnected")
                        self.is_connected = False
                
                self.stop_heartbeat.wait(self.network_config["heartbeat_interval"])
                
            except Exception as e:
                log.error(f"Heartbeat error: {e}")
                self.stop_heartbeat.wait(10)
    
    def ensure_connected(self) -> bool:
        """Ensure device is connected to server"""
        if self.is_connected:
            return True
        
        return self.authenticate_device()
    
    def test_connectivity(self) -> bool:
        """Test basic connectivity to server"""
        try:
            url = f"http://{self.server_host}:{self.server_port}/health"
            response = requests.get(url, timeout=5)
            return response.status_code == 200
        except:
            return False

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
class DispenseService:
    def __init__(self, cfg_path: str, wifi_config: Dict = None):
        with open(cfg_path) as f:
            cfg = json.load(f)

        # Update config with Wi-Fi settings if provided
        if wifi_config:
            cfg["server"]["host"] = wifi_config.get("server_host", cfg["server"]["host"])
            cfg["server"]["port"] = wifi_config.get("server_port", cfg["server"]["port"])
            
            # Save updated config
            with open(cfg_path, 'w') as f:
                json.dump(cfg, f, indent=2)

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
        self.device_auth = DeviceAuth(cfg)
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
class APIHandler(BaseHTTPRequestHandler):
    svc: DispenseService = None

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
    # Load Wi-Fi configuration if available
    wifi_config = None
    if os.path.exists("/boot/wifi_config.json"):
        try:
            with open("/boot/wifi_config.json", 'r') as f:
                wifi_config = json.load(f)
                log.info(f"Loaded Wi-Fi config: {wifi_config.get('ssid', 'Unknown')}")
        except Exception as e:
            log.error(f"Failed to load Wi-Fi config: {e}")
    
    # Start dispense service
    svc = DispenseService("config.json", wifi_config)
    APIHandler.svc = svc
    server = ThreadingHTTPServer((svc.host, svc.port), APIHandler)

    def stop(*_):
        server.shutdown()
        svc.shutdown()

    signal.signal(signal.SIGINT, stop)
    signal.signal(signal.SIGTERM, stop)

    log.info("Dispense API service running on %s:%d", svc.host, svc.port)
    server.serve_forever()

if __name__ == "__main__":
    main()
