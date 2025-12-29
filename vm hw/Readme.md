#### curl :
``change the ip in the curl command to the ip of the vending machine``

curl -X POST http://172.17.0.1:8080/dispense -H "Content-Type: application/json" -d "{\"slot_id\":1,\"no_of_rotation\":3,\"device_id\":\"device123\"}"{"status": "enqueued", "slot_id": 1, "requested_spins": 3}

