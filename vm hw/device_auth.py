#!/usr/bin/env python3
"""
device_auth.py - Device authentication and network management

Handles device registration, JWT token management, and server connectivity.
"""

import os
import json
import time
import requests
import threading
import logging
from typing import Optional, Dict

log = logging.getLogger("device_auth")

class DeviceAuth:
    def __init__(self, config_path: str):
        with open(config_path) as f:
            self.config = json.load(f)
        
        self.server_host = self.config["server"]["host"]
        self.server_port = self.config["server"]["port"]
        self.device_id = self.config["server"]["device_id"]
        self.initial_token = self.config["auth"]["initial_token"]
        self.token_file = self.config["auth"]["token_file"]
        
        self.api_endpoints = self.config["server"]["api_endpoints"]
        self.network_config = self.config["network"]
        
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
