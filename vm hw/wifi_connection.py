#!/usr/bin/env python3
"""
wifi_connection.py - Wi-Fi setup and network management

Handles first boot Wi-Fi access point creation, configuration capture,
and network connectivity management.
"""

import os
import sys
import json
import time
import subprocess
import threading
import requests
import logging
from http.server import HTTPServer, SimpleHTTPRequestHandler
from urllib.parse import urlparse, parse_qs
from typing import Optional, Dict

# Configuration
AP_INTERFACE = "wlan0"
AP_SSID = "VendingMachine-Setup"
AP_PASSWORD = "setup1234"
AP_CHANNEL = 6
AP_IP = "192.168.4.1"
AP_NETMASK = "255.255.255.0"
DHCP_RANGE_START = "192.168.4.2"
DHCP_RANGE_END = "192.168.4.20"
CONFIG_FILE = "/boot/wifi_config.json"
FIRST_BOOT_FLAG = "/boot/first_boot"

logging.basicConfig(
    level=logging.INFO,
    format="%(asctime)s %(levelname-8s %(message)s"
)
log = logging.getLogger("wifi_connection")

class WiFiSetupHandler(SimpleHTTPRequestHandler):
    def do_GET(self):
        if self.path == '/':
            self.serve_setup_page()
        else:
            super().do_GET()
    
    def do_POST(self):
        if self.path == '/configure':
            self.handle_wifi_config()
        else:
            self.send_error(404)
    
    def serve_setup_page(self):
        html = """
<!DOCTYPE html>
<html>
<head>
    <title>Vending Machine - Wi-Fi Setup</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; background: #f5f5f5; }
        .container { max-width: 500px; margin: 0 auto; background: white; padding: 30px; border-radius: 10px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }
        h1 { color: #333; text-align: center; }
        .form-group { margin-bottom: 20px; }
        label { display: block; margin-bottom: 5px; font-weight: bold; }
        input[type="text"], input[type="password"] { width: 100%; padding: 12px; border: 1px solid #ddd; border-radius: 5px; box-sizing: border-box; }
        button { background: #007bff; color: white; padding: 12px 20px; border: none; border-radius: 5px; cursor: pointer; width: 100%; font-size: 16px; }
        button:hover { background: #0056b3; }
        .status { margin-top: 20px; padding: 10px; border-radius: 5px; text-align: center; }
        .success { background: #d4edda; color: #155724; border: 1px solid #c3e6cb; }
        .error { background: #f8d7da; color: #721c24; border: 1px solid #f5c6cb; }
    </style>
</head>
<body>
    <div class="container">
        <h1>🥤 Vending Machine Setup</h1>
        <p>Configure Wi-Fi connection for your vending machine:</p>
        
        <form id="wifiForm" onsubmit="return false;">
            <div class="form-group">
                <label for="ssid">Wi-Fi Network Name (SSID):</label>
                <input type="text" id="ssid" name="ssid" required>
            </div>
            
            <div class="form-group">
                <label for="password">Wi-Fi Password:</label>
                <input type="password" id="password" name="password" required>
            </div>
            
            <div class="form-group">
                <label for="server_host">Server Host/IP:</label>
                <input type="text" id="server_host" name="server_host" value="192.168.1.100" required>
            </div>
            
            <div class="form-group">
                <label for="server_port">Server Port:</label>
                <input type="text" id="server_port" name="server_port" value="8080" required>
            </div>
            
            <button type="button" onclick="submitForm()">Connect & Save</button>
        </form>
        
        <div id="status"></div>
    </div>

    <script>
        function submitForm() {
            const ssid = document.getElementById('ssid').value;
            const password = document.getElementById('password').value;
            const serverHost = document.getElementById('server_host').value;
            const serverPort = document.getElementById('server_port').value;
            
            const statusDiv = document.getElementById('status');
            statusDiv.innerHTML = '<div class="status">Connecting...</div>';
            
            fetch('/configure', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify({
                    ssid: ssid,
                    password: password,
                    server_host: serverHost,
                    server_port: parseInt(serverPort)
                })
            })
            .then(response => response.json())
            .then(data => {
                if (data.success) {
                    statusDiv.innerHTML = '<div class="status success">✓ Configuration saved! Rebooting in 10 seconds...</div>';
                    setTimeout(() => {
                        window.location.reload();
                    }, 10000);
                } else {
                    statusDiv.innerHTML = '<div class="status error">✗ Error: ' + data.error + '</div>';
                }
            })
            .catch(error => {
                statusDiv.innerHTML = '<div class="status error">✗ Connection error</div>';
            });
        }
    </script>
</body>
</html>
        """
        self.send_response(200)
        self.send_header('Content-type', 'text/html')
        self.end_headers()
        self.wfile.write(html.encode())
    
    def handle_wifi_config(self):
        try:
            content_length = int(self.headers['Content-Length'])
            post_data = self.rfile.read(content_length)
            config = json.loads(post_data.decode('utf-8'))
            
            # Save configuration
            with open(CONFIG_FILE, 'w') as f:
                json.dump(config, f, indent=2)
            
            # Update wpa_supplicant
            self.update_wpa_supplicant(config['ssid'], config['password'])
            
            # Remove first boot flag
            if os.path.exists(FIRST_BOOT_FLAG):
                os.remove(FIRST_BOOT_FLAG)
            
            self.send_response(200)
            self.send_header('Content-type', 'application/json')
            self.end_headers()
            self.wfile.write(json.dumps({'success': True}).encode())
            
            # Schedule reboot
            threading.Timer(10.0, reboot_system).start()
            
        except Exception as e:
            self.send_response(500)
            self.send_header('Content-type', 'application/json')
            self.end_headers()
            self.wfile.write(json.dumps({'success': False, 'error': str(e)}).encode())
    
    def update_wpa_supplicant(self, ssid, password):
        wpa_config = f"""
ctrl_interface=DIR=/var/run/wpa_supplicant GROUP=netdev
update_config=1

network={{
    ssid="{ssid}"
    psk="{password}"
    key_mgmt=WPA-PSK
}}
"""
        with open('/etc/wpa_supplicant/wpa_supplicant.conf', 'w') as f:
            f.write(wpa_config)

def reboot_system():
    subprocess.run(['sudo', 'reboot'])

def setup_access_point():
    """Configure and start access point"""
    log.info("Setting up access point...")
    
    # Create hostapd config
    hostapd_config = f"""
interface={AP_INTERFACE}
driver=nl80211
ssid={AP_SSID}
hw_mode=g
channel={AP_CHANNEL}
wmm_enabled=0
macaddr_acl=0
auth_algs=1
ignore_broadcast_ssid=0
wpa=2
wpa_passphrase={AP_PASSWORD}
wpa_key_mgmt=WPA-PSK
wpa_pairwise=TKIP
rsn_pairwise=CCMP
"""
    
    with open('/tmp/hostapd.conf', 'w') as f:
        f.write(hostapd_config)
    
    # Create dnsmasq config
    dnsmasq_config = f"""
interface={AP_INTERFACE}
dhcp-range={DHCP_RANGE_START},{DHCP_RANGE_END},12h
dhcp-option=3,{AP_IP}
dhcp-option=6,{AP_IP}
server=8.8.8.8
domain-needed
bogus-priv
"""
    
    with open('/tmp/dnsmasq.conf', 'w') as f:
        f.write(dnsmasq_config)
    
    # Configure interface
    subprocess.run(['sudo', 'ifconfig', AP_INTERFACE, AP_IP, 'netmask', AP_NETMASK])
    subprocess.run(['sudo', 'systemctl', 'stop', 'wpa_supplicant'])
    subprocess.run(['sudo', 'dnsmasq', '-C', '/tmp/dnsmasq.conf'])
    subprocess.run(['sudo', 'hostapd', '/tmp/hostapd.conf'])

def start_setup_server():
    """Start the web server for configuration"""
    os.chdir('/tmp')
    server = HTTPServer((AP_IP, 80), WiFiSetupHandler)
    log.info(f"Setup server running on http://{AP_IP}")
    server.serve_forever()

def wait_for_network(timeout=120):
    """Wait for network connectivity"""
    log.info("Waiting for network connectivity...")
    
    for i in range(timeout):
        try:
            # Check if we can reach the gateway
            result = subprocess.run(['ping', '-c', '1', '-W', '2', '8.8.8.8'], 
                                  capture_output=True, text=True)
            if result.returncode == 0:
                log.info("Network connectivity established")
                return True
        except:
            pass
        
        if i % 10 == 0:
            log.info(f"Still waiting for network... ({i}/{timeout}s)")
        time.sleep(1)
    
    log.warning("Network timeout reached")
    return False

def load_wifi_config():
    """Load Wi-Fi configuration if available"""
    if os.path.exists(CONFIG_FILE):
        try:
            with open(CONFIG_FILE, 'r') as f:
                return json.load(f)
        except Exception as e:
            log.error(f"Failed to load Wi-Fi config: {e}")
    return None

def main():
    """Main Wi-Fi connection logic"""
    log.info("Wi-Fi connection manager starting...")
    
    # Check if first boot
    if os.path.exists(FIRST_BOOT_FLAG):
        log.info("First boot detected. Starting Wi-Fi setup...")
        
        # Start AP setup in background
        ap_thread = threading.Thread(target=setup_access_point)
        ap_thread.daemon = True
        ap_thread.start()
        
        # Wait a bit for AP to be ready
        time.sleep(5)
        
        # Start web server
        start_setup_server()
    else:
        log.info("Normal boot. Waiting for network connectivity...")
        wait_for_network()
        
        # Load and return Wi-Fi config for motor service
        config = load_wifi_config()
        if config:
            log.info(f"Loaded Wi-Fi config: {config.get('ssid', 'Unknown')}")
        else:
            log.warning("No Wi-Fi config found")
        
        return config

if __name__ == "__main__":
    main()
