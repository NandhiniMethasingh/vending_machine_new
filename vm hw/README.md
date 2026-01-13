# Vending Machine Pi Setup

This directory contains the Raspberry Pi software for the vending machine system.

## Features

- **First Boot Wi-Fi Setup**: Creates access point for initial configuration
- **Device Authentication**: JWT-based authentication with backend server
- **Motor Control**: IR-validated motor dispensing system
- **Network Management**: Automatic reconnection and heartbeat monitoring
- **Systemd Service**: Auto-start on boot

## Files

- `startup.py` - Main startup script
- `wifi_setup.py` - Wi-Fi access point and configuration web interface
- `device_auth.py` - Device authentication and network management
- `motor_dispense_service.py` - Motor control and HTTP API
- `config.json` - Device configuration
- `setup.sh` - Installation script
- `vending-machine.service` - Systemd service file
- `requirements.txt` - Python dependencies

## Setup Instructions

### 1. Copy Files to Pi

```bash
# Copy all files to the Raspberry Pi
scp -r vm-hw/ pi@raspberrypi:~/
```

### 2. Run Setup Script

```bash
ssh pi@raspberrypi
cd vm-hw
sudo chmod +x setup.sh
sudo ./setup.sh
```

### 3. First Boot Configuration

1. The Pi will reboot and create a Wi-Fi access point named `VendingMachine-Setup`
2. Connect to it with password `setup1234`
3. Open http://192.168.4.1 in your browser
4. Configure your Wi-Fi network and server settings:
   - Wi-Fi SSID and password
   - Server host/IP and port
5. The Pi will reboot and connect to your network

### 4. Verify Operation

```bash
# Check service status
sudo systemctl status vending-machine

# View logs
sudo journalctl -u vending-machine -f

# Test API (with valid JWT token)
curl -X POST http://PI_IP:8080/dispense \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -H "X-Device-ID: vm_pi_001" \
  -d '[{"slot_id":1,"no_of_rotation":2,"device_id":"vm_pi_001"}]'
```

## Configuration

### config.json

```json
{
  "chip": 0,
  "debounce_micros": 5000,
  "ir_confirm_pin": 23,
  "ir_high_confirm_sec": 1.0,
  "motors": [
    {
      "slot_id": 1,
      "name": "motor_1",
      "relay_pin": 17,
      "sensor_pin": 27,
      "relay_active_level": 0,
      "min_spin_time": 0.25
    }
  ],
  "server": {
    "host": "192.168.1.100",
    "port": 8080,
    "device_id": "vm_pi_001",
    "api_endpoints": {
      "register": "/api/device/register",
      "authenticate": "/api/device/auth",
      "heartbeat": "/api/device/heartbeat"
    }
  },
  "network": {
    "connection_timeout": 30,
    "retry_interval": 60,
    "heartbeat_interval": 300
  },
  "auth": {
    "token_file": "device_token.json",
    "initial_token": "vending_device_initial_token_2024"
  }
}
```

## API Endpoints

### Device Registration (First Connection)

```bash
POST /api/device/register
{
  "device_id": "vm_pi_001",
  "initial_token": "vending_device_initial_token_2024",
  "device_type": "vending_machine"
}

Response:
{
  "jwt_token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```

### Device Authentication (Reconnect)

```bash
POST /api/device/auth
Headers: Authorization: Bearer JWT_TOKEN
{
  "device_id": "vm_pi_001"
}

Response:
{
  "valid": true
}
```

### Heartbeat

```bash
POST /api/device/heartbeat
Headers: Authorization: Bearer JWT_TOKEN
{
  "device_id": "vm_pi_001",
  "status": "online"
}
```

### Dispense Command

```bash
POST /dispense
Headers: 
  Authorization: Bearer JWT_TOKEN
  X-Device-ID: vm_pi_001
{
  "slot_id": 1,
  "no_of_rotation": 2,
  "device_id": "vm_pi_001"
}
```

## Troubleshooting

### Service Not Starting

```bash
# Check logs
sudo journalctl -u vending-machine -n 50

# Check configuration
python3 -c "import json; print(json.load(open('config.json')))"

# Test GPIO access
python3 -c "import lgpio; print('GPIO OK')"
```

### Wi-Fi Setup Issues

```bash
# Check AP status
sudo systemctl status hostapd
sudo systemctl status dnsmasq

# Check network interfaces
ifconfig wlan0
```

### Authentication Issues

```bash
# Check stored token
cat device_token.json

# Test server connectivity
curl http://SERVER_IP:SERVER_PORT/health
```

## Manual Configuration

If the automatic setup fails, you can manually configure:

1. Configure Wi-Fi:
```bash
sudo nano /etc/wpa_supplicant/wpa_supplicant.conf
```

2. Update config.json with server details

3. Remove first boot flag:
```bash
sudo rm /boot/first_boot
```

4. Restart service:
```bash
sudo systemctl restart vending-machine
```
