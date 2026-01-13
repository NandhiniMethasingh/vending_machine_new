#!/bin/bash
# setup.sh - Installation script for vending machine Pi

set -e

echo "=== Vending Machine Pi Setup ==="

# Check if running as root
if [ "$EUID" -ne 0 ]; then
    echo "Please run as root (sudo ./setup.sh)"
    exit 1
fi

# Update system packages
echo "Updating system packages..."
apt-get update
apt-get upgrade -y

# Install required packages
echo "Installing required packages..."
apt-get install -y \
    python3 \
    python3-pip \
    hostapd \
    dnsmasq \
    net-tools \
    wireless-tools \
    rfkill \
    git \
    curl \
    wget \
    systemd

# Install Python dependencies
echo "Installing Python dependencies..."
pip3 install requests lgpio

# Create application directory
APP_DIR="/home/pi/vm-hw"
echo "Creating application directory at $APP_DIR..."
mkdir -p $APP_DIR

# Copy files (assuming script is run from the vm-hw directory)
echo "Copying application files..."
cp -r . $APP_DIR/
chown -R pi:pi $APP_DIR

# Install systemd service
echo "Installing systemd service..."
cp vending-machine.service /etc/systemd/system/
systemctl daemon-reload
systemctl enable vending-machine.service

# Configure network interfaces for AP mode
echo "Configuring network interfaces..."
cat > /etc/dhcpcd.conf << 'EOF'
# Vending Machine AP Configuration
interface wlan0
static ip_address=192.168.4.1/24
nohook wpa_supplicant
EOF

# Create first boot flag
echo "Creating first boot flag..."
touch /boot/first_boot
chown pi:pi /boot/first_boot

# Set up script permissions
chmod +x $APP_DIR/*.py
chown -R pi:pi $APP_DIR

echo ""
echo "=== Setup Complete ==="
echo "The vending machine service will start automatically on boot."
echo ""
echo "On first boot:"
echo "1. The Pi will create a Wi-Fi access point named 'VendingMachine-Setup'"
echo "2. Connect to it with password 'setup1234'"
echo "3. Open http://192.168.4.1 in your browser"
echo "4. Configure your Wi-Fi network and server settings"
echo "5. The Pi will reboot and connect to your network"
echo ""
echo "To start the service manually:"
echo "sudo systemctl start vending-machine"
echo ""
echo "To view logs:"
echo "sudo journalctl -u vending-machine -f"
echo ""
echo "Rebooting in 10 seconds..."
sleep 10
reboot
