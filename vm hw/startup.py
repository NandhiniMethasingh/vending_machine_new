#!/usr/bin/env python3
"""
startup.py - Simple startup script for vending machine Pi

Uses wifi_connection.py for setup and dispense_api.py for motor service.
"""

import os
import sys
import time
import logging

logging.basicConfig(
    level=logging.INFO,
    format="%(asctime)s %(levelname-8s %(message)s"
)
log = logging.getLogger("startup")

FIRST_BOOT_FLAG = "/boot/first_boot"

def main():
    """Main startup logic"""
    log.info("Vending Machine Pi starting up...")
    
    # Check if first boot
    if os.path.exists(FIRST_BOOT_FLAG):
        log.info("First boot detected - starting Wi-Fi setup")
        try:
            import wifi_connection
            wifi_connection.main()
        except Exception as e:
            log.error(f"Wi-Fi setup failed: {e}")
            # Continue to motor service anyway
    else:
        log.info("Normal boot - starting dispense API service")
        try:
            import dispense_api
            dispense_api.main()
        except Exception as e:
            log.error(f"Dispense API service failed: {e}")
            sys.exit(1)

if __name__ == "__main__":
    main()
