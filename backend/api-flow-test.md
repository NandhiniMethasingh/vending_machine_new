### Vending Machine Public API Flow Test

This document demonstrates the enhanced API flow for accessing vending machine inventory.

## API Flow

### 1. Initial Request - Check Machine
```http
GET /api/v1/machines/public/VM001
```

**Response (No sessionId provided):**
```json
{
  "requiresSession": true,
  "message": "Session required to access machine inventory",
  "tempUserRegisterUrl": "/api/v1/temp-user/register"
}
```

### 2. Register Temporary User
```http
POST /api/v1/temp-user/register
Content-Type: application/json

{
  "name": "John Doe",
  "email": "john@example.com",
  "mobile": "9876543210",
  "deviceId": "device123"
}
```

**Response:**
```json
{
  "sessionId": "abc123def456",
  "name": "John Doe",
  "message": "Temporary user registered successfully",
  "success": true
}
```

### 3. Access Machine with Session
```http
GET /api/v1/machines/public/VM001?sessionId=abc123def456
```

**Response (Redirect to with-session endpoint):**
```
HTTP/1.1 302 Found
Location: /api/v1/machines/public/VM001/with-session/abc123def456
```

### 4. Get Machine Inventory with Session
```http
GET /api/v1/machines/public/VM001/with-session/abc123def456
```

**Response:**
```json
{
  "machine": {
    "id": "VM001",
    "location": "Machine Location",
    "status": 1
  },
  "user": {
    "sessionId": "abc123def456",
    "name": "John Doe",
    "email": "john@example.com",
    "mobile": "9876543210"
  },
  "products": [
    {
      "slotId": "1",
      "productId": "101",
      "name": "Energy Drink",
      "price": 45.00,
      "stock": 12,
      "image": "https://example.com/image.jpg"
    },
    {
      "slotId": "2",
      "productId": "102",
      "name": "Water Bottle",
      "price": 25.00,
      "stock": 20,
      "image": "https://example.com/water.jpg"
    }
  ]
}
```

## Implementation Details

### Key Features:
1. **Session-based Access**: Users must register temporarily to access machine inventory
2. **Automatic Redirect**: Providing sessionId redirects to the full inventory endpoint
3. **Real-time Pricing**: Uses RateCard repository to get current prices
4. **Stock Information**: Shows current stock levels from inventory
5. **User Context**: Includes user information in the response

### Security Considerations:
- Session validation is performed on each request
- Temporary users are tracked by sessionId and deviceId
- No expiry check currently (can be added if needed)

### Error Handling:
- Machine not found: 404 response
- Invalid session: 400 response
- Missing session: Returns registration prompt

## Testing with curl

```bash
# Step 1: Check machine without session
curl -X GET "http://localhost:8080/api/v1/machines/public/VM001"

# Step 2: Register temporary user
curl -X POST "http://localhost:8080/api/v1/temp-user/register" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Test User",
    "email": "test@example.com",
    "mobile": "1234567890",
    "deviceId": "test-device"
  }'

# Step 3: Get machine inventory with session
curl -X GET "http://localhost:8080/api/v1/machines/public/VM001/with-session/YOUR_SESSION_ID"
```
