#!/usr/bin/env python3
"""
pi_side_websocket_test.py

WebSocket test client that simulates Pi4 behavior
Connects to backend and logs all communication with timestamps
No hardware dependencies - simulates successful dispensing
"""

import json
import logging
import threading
import time
import websocket
from datetime import datetime
from typing import Dict, Optional

# --------------------------
# Configuration (hardcoded from config.json)
# --------------------------
CONFIG = {
    "server": {
        "host": "192.168.0.108",
        "port": 8080,
        "device_id": "1"
    },
    "network": {
        "heartbeat_interval": 30,
        "retry_interval": 5
    },
    "motors": [
        {
            "slot_id": 1,
            "name": "motor_1",
            "relay_pin": 17,
            "sensor_pin": 27,
            "relay_active_level": 0,
            "min_spin_time": 0.25
        },
        {
            "slot_id": 2,
            "name": "motor_2",
            "relay_pin": 18,
            "sensor_pin": 22,
            "relay_active_level": 0,
            "min_spin_time": 0.25
        }
    ]
}

# --------------------------
# Logging
# --------------------------
logging.basicConfig(
    level=logging.INFO,
    format="%(asctime)s %(levelname)-8s %(threadName)s %(message)s"
)
logger = logging.getLogger("pi_simulator")

# --------------------------
# WebSocket Client Simulator
# --------------------------
class PiWebSocketSimulator:
    def __init__(self):
        self.backend_url = f"ws://{CONFIG['server']['host']}:{CONFIG['server']['port']}/api/v1/ws/vending-raw"
        self.machine_id = CONFIG['server']['device_id']
        self.ws: Optional[websocket.WebSocketApp] = None
        self.is_connected = False
        self.should_reconnect = True
        self.heartbeat_thread = None
        self.reconnect_thread = None

    def log_with_time(self, message: str, level: str = "INFO"):
        """Log message with timestamp"""
        timestamp = datetime.now().strftime("%Y-%m-%d %H:%M:%S.%f")[:-3]
        print(f"[{timestamp}] {level}: {message}")
        logger.info(message)

    def on_open(self, ws):
        self.log_with_time("WebSocket connection opened", "INFO")
        self.is_connected = True
        
        # Send connect message (same format as original Pi)
        connect_msg = {
            "type": "CONNECT",
            "machine_id": self.machine_id,
            "timestamp": int(time.time() * 1000),
            "data": {"status": "ready"}
        }
        self.log_with_time(f"Sending CONNECT: {json.dumps(connect_msg)}", "SEND")
        ws.send(json.dumps(connect_msg))
        
        # Start heartbeat
        self.start_heartbeat()

    def on_message(self, ws, message):
        self.log_with_time(f"Received: {message}", "RECV")
        
        try:
            data = json.loads(message)
            msg_type = data.get("type")
            
            if msg_type == "VEND_REQUEST":
                self.handle_vend_request(data)
            elif msg_type == "HEARTBEAT":
                self.log_with_time("Heartbeat response received", "INFO")
            elif msg_type == "CONNECT":
                self.log_with_time("Connection acknowledged by server", "INFO")
            else:
                self.log_with_time(f"Unknown message type: {msg_type}", "WARN")
                
        except Exception as e:
            self.log_with_time(f"Error processing message: {e}", "ERROR")

    def on_error(self, ws, error):
        self.log_with_time(f"WebSocket error: {error}", "ERROR")

    def on_close(self, ws, close_status_code, close_msg):
        self.log_with_time(f"WebSocket connection closed: {close_status_code} - {close_msg}", "WARN")
        self.is_connected = False
        self.stop_heartbeat()
        
        if self.should_reconnect:
            self.start_reconnect()

    def handle_vend_request(self, data):
        """Handle vend request by simulating successful dispensing"""
        try:
            vend_data = data.get("data")
            slot_id = vend_data.get("slot_id")
            quantity = vend_data.get("quantity", 1)
            
            self.log_with_time(f"Processing vend request: slot {slot_id}, quantity {quantity}", "INFO")
            
            # Send processing status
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
            self.log_with_time(f"Sending STATUS (processing): {json.dumps(status_msg)}", "SEND")
            self.ws.send(json.dumps(status_msg))
            
            # Simulate dispensing delay
            time.sleep(2)
            
            # Send dispensing status
            status_msg = {
                "type": "VEND_STATUS",
                "machine_id": self.machine_id,
                "timestamp": int(time.time() * 1000),
                "data": {
                    "slot_id": slot_id,
                    "status": "dispensing",
                    "message": f"Dispensing from slot {slot_id}"
                }
            }
            self.log_with_time(f"Sending STATUS (dispensing): {json.dumps(status_msg)}", "SEND")
            self.ws.send(json.dumps(status_msg))
            
            # Simulate more dispensing time
            time.sleep(3)
            
            # Send completed status
            status_msg = {
                "type": "VEND_STATUS",
                "machine_id": self.machine_id,
                "timestamp": int(time.time() * 1000),
                "data": {
                    "slot_id": slot_id,
                    "status": "completed",
                    "message": f"Dispensing completed for slot {slot_id}"
                }
            }
            self.log_with_time(f"Sending STATUS (completed): {json.dumps(status_msg)}", "SEND")
            self.ws.send(json.dumps(status_msg))
            
        except Exception as e:
            self.log_with_time(f"Error handling vend request: {e}", "ERROR")
            
            error_msg = {
                "type": "ERROR",
                "machine_id": self.machine_id,
                "timestamp": int(time.time() * 1000),
                "data": {
                    "error": str(e),
                    "message": "Failed to process vend request"
                }
            }
            self.log_with_time(f"Sending ERROR: {json.dumps(error_msg)}", "SEND")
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
                self.log_with_time(f"Sending HEARTBEAT: {json.dumps(heartbeat_msg)}", "SEND")
                self.ws.send(json.dumps(heartbeat_msg))
                time.sleep(CONFIG['network']['heartbeat_interval'])
            except Exception as e:
                self.log_with_time(f"Heartbeat error: {e}", "ERROR")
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
                self.log_with_time(f"Attempting to reconnect in {CONFIG['network']['retry_interval']} seconds...", "INFO")
                time.sleep(CONFIG['network']['retry_interval'])
                
                if self.should_reconnect:
                    self.log_with_time("Reconnecting to WebSocket...", "INFO")
                    self.connect()
                    
            except Exception as e:
                self.log_with_time(f"Reconnection error: {e}", "ERROR")

    def connect(self):
        try:
            self.log_with_time("Initializing WebSocket connection...", "INIT")
            self.log_with_time(f"Connecting to: {self.backend_url}", "INFO")
            
            self.ws = websocket.WebSocketApp(
                self.backend_url,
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
            self.log_with_time(f"Failed to connect to WebSocket: {e}", "ERROR")
            raise

    def disconnect(self):
        self.log_with_time("Initiating disconnect...", "INFO")
        self.should_reconnect = False
        self.stop_heartbeat()
        
        if self.ws:
            self.ws.close()

# --------------------------
# Main Runner
# --------------------------
def run_pi_simulator():
    print("=" * 60)
    print("PI4 WEBSOCKET SIMULATOR")
    print("=" * 60)
    print(f"Backend URL: ws://{CONFIG['server']['host']}:{CONFIG['server']['port']}/api/v1/ws/vending-raw")
    print(f"Machine ID: {CONFIG['server']['device_id']}")
    print(f"Heartbeat Interval: {CONFIG['network']['heartbeat_interval']} seconds")
    print(f"Retry Interval: {CONFIG['network']['retry_interval']} seconds")
    print("=" * 60)
    
    # Initialize simulator
    simulator = PiWebSocketSimulator()
    
    try:
        # Connect to WebSocket
        simulator.connect()
        
        # Keep main thread alive
        while simulator.should_reconnect:
            time.sleep(1)
            
    except KeyboardInterrupt:
        print("\n" + "=" * 60)
        print("SHUTDOWN INITIATED")
        print("=" * 60)
        simulator.log_with_time("Interrupted by user", "INFO")
    finally:
        simulator.disconnect()
        simulator.log_with_time("Simulator shutdown complete", "INFO")
        print("=" * 60)

if __name__ == "__main__":
    run_pi_simulator()
