# Vending Machine API Testing Guide

## Complete API Flow with curl Commands and Responses

### 1. Validate Existing Session
```bash
curl -X GET "http://localhost:8080/api/v1/temp-user/validate/bafeec9bed4c41bdb72bb362335fc0dd"
```

**Possible Responses:**

**Success (Valid Session):**
```json
{
  "sessionId": "bafeec9bed4c41bdb72bb362335fc0dd",
  "name": "John",
  "message": "Session is valid",
  "success": true
}
```

**Error (Invalid Session):**
```json
{
  "sessionId": null,
  "name": null,
  "message": "Invalid session",
  "success": false
}
```

---

### 2. Register New Temporary User
```bash
curl -X POST "http://localhost:8080/api/v1/temp-user/register" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Alice Smith",
    "email": "alice@example.com",
    "mobile": "9876543210",
    "deviceId": "android-device-123"
  }'
```

**Possible Responses:**

**Success (New User):**
```json
{
  "sessionId": "a1b2c3d4e5f6789012345678901234ab",
  "name": "Alice Smith",
  "message": "Temporary user registered successfully",
  "success": true
}
```

**Success (Existing User - Same Device/Email):**
```json
{
  "sessionId": "existing-session-id-123",
  "name": "Alice Smith",
  "message": "User already registered, returning existing session",
  "success": true
}
```

---

### 3. Check Machine Without Session
```bash
curl -X GET "http://localhost:8080/api/v1/machines/public/VM001"
```

**Possible Responses:**

**Session Required:**
```json
{
  "requiresSession": true,
  "message": "Session required to access machine inventory",
  "tempUserRegisterUrl": "/api/v1/temp-user/register"
}
```

**Machine Not Found:**
```json
{
  "timestamp": "2025-12-29T14:36:00.000+00:00",
  "status": 404,
  "error": "Not Found",
  "path": "/api/v1/machines/public/INVALID_MACHINE"
}
```

---

### 4. Check Machine With Invalid Session
```bash
curl -X GET "http://localhost:8080/api/v1/machines/public/VM001?sessionId=invalid-session-id"
```

**Response:**
```json
{
  "requiresSession": true,
  "message": "Session required to access machine inventory",
  "tempUserRegisterUrl": "/api/v1/temp-user/register"
}
```

---

### 5. Check Machine With Valid Session (Redirect)
```bash
curl -v -X GET "http://localhost:8080/api/v1/machines/public/VM001?sessionId=a1b2c3d4e5f6789012345678901234ab"
```

**Response (HTTP 302 Redirect):**
```http
HTTP/1.1 302 Found
Location: http://localhost:8080/api/v1/machines/public/VM001/with-session/a1b2c3d4e5f6789012345678901234ab
Content-Length: 0
Date: Sun, 29 Dec 2025 09:06:00 GMT
```

---

### 6. Get Machine Inventory With Session
```bash
curl -X GET "http://localhost:8080/api/v1/machines/public/VM001/with-session/a1b2c3d4e5f6789012345678901234ab"
```

**Possible Responses:**

**Success (Full Inventory):**
```json
{
  "machine": {
    "id": "VM001",
    "location": "Machine Location",
    "status": 1
  },
  "user": {
    "sessionId": "a1b2c3d4e5f6789012345678901234ab",
    "name": "Alice Smith",
    "email": "alice@example.com",
    "mobile": "9876543210"
  },
  "products": [
    {
      "slotId": "1",
      "productId": "101",
      "name": "Energy Drink",
      "price": 45.00,
      "stock": 12,
      "image": "https://example.com/images/energy-drink.jpg"
    },
    {
      "slotId": "2",
      "productId": "102",
      "name": "Water Bottle",
      "price": 25.00,
      "stock": 20,
      "image": "https://example.com/images/water-bottle.jpg"
    },
    {
      "slotId": "3",
      "productId": "103",
      "name": "Chips",
      "price": 30.00,
      "stock": 8,
      "image": "https://example.com/images/chips.jpg"
    }
  ]
}
```

**Error (Invalid Session):**
```json
{
  "timestamp": "2025-12-29T14:36:00.000+00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "",
  "path": "/api/v1/machines/public/VM001/with-session/invalid-session"
}
```

**Error (Machine Not Found):**
```json
{
  "timestamp": "2025-12-29T14:36:00.000+00:00",
  "status": 404,
  "error": "Not Found",
  "path": "/api/v1/machines/public/INVALID_MACHINE/with-session/a1b2c3d4e5f6789012345678901234ab"
}
```

---

### 7. Get User By Device ID
```bash
curl -X GET "http://localhost:8080/api/v1/temp-user/device/android-device-123"
```

**Possible Responses:**

**Success:**
```json
{
  "sessionId": "a1b2c3d4e5f6789012345678901234ab",
  "name": "Alice Smith",
  "message": "Device user found",
  "success": true
}
```

**Error (Device Not Found):**
```json
{
  "timestamp": "2025-12-29T14:36:00.000+00:00",
  "status": 404,
  "error": "Not Found",
  "path": "/api/v1/temp-user/device/unknown-device"
}
```

---

## Complete Testing Script

### Bash Script for Automated Testing
```bash
#!/bin/bash

BASE_URL="http://localhost:8080/api/v1"

echo "=== Vending Machine API Test ==="

# Step 1: Register user
echo "1. Registering temporary user..."
REGISTER_RESPONSE=$(curl -s -X POST "$BASE_URL/temp-user/register" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Test User",
    "email": "test@example.com",
    "mobile": "1234567890",
    "deviceId": "test-device-script"
  }')

echo "Register Response: $REGISTER_RESPONSE"

# Extract session ID
SESSION_ID=$(echo $REGISTER_RESPONSE | grep -o '"sessionId":"[^"]*"' | cut -d'"' -f4)
echo "Extracted Session ID: $SESSION_ID"

# Step 2: Validate session
echo -e "\n2. Validating session..."
curl -s -X GET "$BASE_URL/temp-user/validate/$SESSION_ID" | jq .

# Step 3: Check machine without session
echo -e "\n3. Checking machine without session..."
curl -s -X GET "$BASE_URL/machines/public/VM001" | jq .

# Step 4: Check machine with session
echo -e "\n4. Checking machine with session..."
curl -s -X GET "$BASE_URL/machines/public/VM001/with-session/$SESSION_ID" | jq .

echo -e "\n=== Test Complete ==="
```

### PowerShell Script for Windows Testing
```powershell
$BASE_URL = "http://localhost:8080/api/v1"

Write-Host "=== Vending Machine API Test ==="

# Step 1: Register user
Write-Host "1. Registering temporary user..."
$registerResponse = Invoke-RestMethod -Uri "$BASE_URL/temp-user/register" -Method Post -ContentType "application/json" -Body '{
    "name": "Test User",
    "email": "test@example.com", 
    "mobile": "1234567890",
    "deviceId": "test-device-powershell"
}' | ConvertTo-Json

Write-Host "Register Response: $registerResponse"

# Extract session ID
$sessionId = ($registerResponse | ConvertFrom-Json).sessionId
Write-Host "Extracted Session ID: $sessionId"

# Step 2: Validate session
Write-Host "`n2. Validating session..."
Invoke-RestMethod -Uri "$BASE_URL/temp-user/validate/$sessionId" -Method Get | ConvertTo-Json

# Step 3: Check machine without session
Write-Host "`n3. Checking machine without session..."
Invoke-RestMethod -Uri "$BASE_URL/machines/public/VM001" -Method Get | ConvertTo-Json

# Step 4: Check machine with session
Write-Host "`n4. Checking machine with session..."
Invoke-RestMethod -Uri "$BASE_URL/machines/public/VM001/with-session/$sessionId" -Method Get | ConvertTo-Json

Write-Host "`n=== Test Complete ==="
```

## Error Codes Summary

| Status Code | Meaning | When Occurs |
|-------------|---------|-------------|
| 200 | Success | Valid requests |
| 302 | Redirect | Valid sessionId provided to main endpoint |
| 400 | Bad Request | Invalid sessionId |
| 404 | Not Found | Machine or user not found |

## Tips for Testing

1. **Use `-v` flag** with curl to see full HTTP headers and redirects
2. **Save session IDs** to variables for easier testing
3. **Test edge cases**: invalid machines, invalid sessions, missing required fields
4. **Check database** after registration to verify data persistence
5. **Monitor logs** for any SQL errors or exceptions
