# Vending Machine Backend API Documentation

This document provides comprehensive documentation for all API endpoints available in the Vending Machine Backend service.

## Base URL
```
http://localhost:8080
```

## Common Response Format

All API responses follow a standardized format using the `ApiResponse` wrapper:

```json
{
  "success": true,
  "message": "Operation successful",
  "data": { ... },
  "errorCode": null,
  "timestamp": "2024-01-01T12:00:00"
}
```

### Response Fields
- **success**: Boolean indicating if the operation was successful
- **message**: Human-readable message describing the result
- **data**: The actual response payload (varies by endpoint)
- **errorCode**: Error code (only present when success is false)
- **timestamp**: ISO timestamp of the response

---

## Authentication APIs

### POST /auth/login
**Description**: Authenticate user and return JWT token for subsequent API calls.

**Request Parameters**:
- `email` (query param, required): User email address
- `password` (query param, required): User password

**Request Example**:
```
POST /auth/login?email=user@example.com&password=password123
```

**Response Payload**:
```json
{
  "success": true,
  "message": "Login successful",
  "data": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "errorCode": null,
  "timestamp": "2024-01-01T12:00:00"
}
```

**Error Response**:
```json
{
  "success": false,
  "message": "Invalid credentials",
  "errorCode": "AUTH_FAILED",
  "timestamp": "2024-01-01T12:00:00"
}
```

---

### GET /auth/health
**Description**: Health check endpoint to verify the authentication service is running.

**Request Parameters**: None

**Response Payload**:
```json
{
  "success": true,
  "message": "Auth service is running",
  "data": "Auth service is running",
  "errorCode": null,
  "timestamp": "2024-01-01T12:00:00"
}
```

---

## Cart Management APIs

### POST /cart/create
**Description**: Creates a new shopping cart for guest users (via sessionId) or logged-in users (via userId).

**Request Body**:
```json
{
  "machineId": 1,
  "sessionId": "guest-session-123",
  "userId": null
}
```

**Request Fields**:
- `machineId`: Integer - Vending machine ID (required)
- `sessionId`: String - Guest session identifier (optional)
- `userId`: Integer - Logged-in user ID (optional)

**Response Payload**:
```json
{
  "success": true,
  "message": "Cart created successfully",
  "data": {
    "cartId": 123,
    "sessionId": "guest-session-123",
    "vmMchId": 1,
    "items": [],
    "totalItems": 0,
    "totalAmount": 0.00,
    "message": "Cart created successfully"
  },
  "errorCode": null,
  "timestamp": "2024-01-01T12:00:00"
}
```

---

### GET /cart
**Description**: Retrieves an existing cart by session ID or user ID.

**Request Parameters**:
- `sessionId` (query param, optional): Guest session identifier
- `userId` (query param, optional): Logged-in user ID

**Request Example**:
```
GET /cart?sessionId=guest-session-123
```

**Response Payload**:
```json
{
  "success": true,
  "message": "Cart retrieved successfully",
  "data": {
    "cartId": 123,
    "sessionId": "guest-session-123",
    "vmMchId": 1,
    "items": [
      {
        "itemId": 456,
        "quantity": 2,
        "itemName": "Soda",
        "itemDescription": "Refreshing cola drink",
        "itemImageUrl": "https://example.com/soda.jpg",
        "itemCategory": 1,
        "unitPrice": 1.50,
        "totalAmount": 3.00
      }
    ],
    "totalItems": 2,
    "totalAmount": 3.00,
    "message": "Cart retrieved successfully"
  },
  "errorCode": null,
  "timestamp": "2024-01-01T12:00:00"
}
```

---

### POST /cart/items
**Description**: Adds or updates multiple items in the cart. If an item already exists, its quantity is updated.

**Request Body**:
```json
{
  "sessionId": "guest-session-123",
  "userId": null,
  "items": [
    {
      "itemId": 456,
      "quantity": 2
    },
    {
      "itemId": 457,
      "quantity": 1
    }
  ]
}
```

**Request Fields**:
- `sessionId`: String - Guest session identifier (optional)
- `userId`: Integer - Logged-in user ID (optional)
- `items`: Array of ItemQuantityRequest objects
  - `itemId`: Integer - Item ID to add/update
  - `quantity`: Integer - Quantity to set (not add)

**Response Payload**: Same format as GET /cart response

---

### DELETE /cart/items
**Description**: Removes multiple items from the cart.

**Request Body**:
```json
{
  "sessionId": "guest-session-123",
  "userId": null,
  "itemIds": [456, 457]
}
```

**Request Fields**:
- `sessionId`: String - Guest session identifier (optional)
- `userId`: Integer - Logged-in user ID (optional)
- `itemIds`: Array of Integers - Item IDs to remove from cart

**Response Payload**: Same format as GET /cart response

---

### POST /cart/checkout
**Description**: Converts the cart to an order and initiates the payment process.

**Request Body**:
```json
{
  "sessionId": "guest-session-123",
  "userId": null,
  "paymentMode": "CREDIT_CARD"
}
```

**Request Fields**:
- `sessionId`: String - Guest session identifier (optional)
- `userId`: Integer - Logged-in user ID (optional)
- `paymentMode`: String - Payment method (e.g., "CREDIT_CARD", "CASH", "DIGITAL_WALLET")

**Response Payload**:
```json
{
  "success": true,
  "message": "Checkout initiated successfully",
  "data": "ORDER-12345",
  "errorCode": null,
  "timestamp": "2024-01-01T12:00:00"
}
```

---

## Vending Dashboard APIs

### GET /dashboard/machine/{machineId}
**Description**: Retrieves all items with quantity and pricing for a specific vending machine. Requires JWT authentication.

**Request Parameters**:
- `machineId` (path param, required): Vending machine ID (must be positive integer)

**Request Headers**:
- `Authorization: Bearer <JWT_TOKEN>`

**Request Example**:
```
GET /dashboard/machine/1
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

**Response Payload**:
```json
{
  "success": true,
  "message": "Items retrieved successfully",
  "data": {
    "items": [
      {
        "itemId": 456,
        "itemName": "Soda",
        "itemDescription": "Refreshing cola drink",
        "itemImageUrl": "https://example.com/soda.jpg",
        "itemCategory": 1,
        "quantity": 10,
        "price": 1.50
      },
      {
        "itemId": 457,
        "itemName": "Chips",
        "itemDescription": "Crunchy potato chips",
        "itemImageUrl": "https://example.com/chips.jpg",
        "itemCategory": 2,
        "quantity": 5,
        "price": 2.00
      }
    ],
    "machineId": 1,
    "message": "Items retrieved successfully"
  },
  "errorCode": null,
  "timestamp": "2024-01-01T12:00:00"
}
```

**Error Response**:
```json
{
  "success": false,
  "message": "Machine ID must be positive",
  "errorCode": "INVALID_REQUEST",
  "timestamp": "2024-01-01T12:00:00"
}
```

---

### GET /dashboard/health
**Description**: Health check endpoint to verify the dashboard service is running. No authentication required.

**Request Parameters**: None

**Response Payload**:
```json
{
  "success": true,
  "message": "Dashboard service is running",
  "data": "Dashboard service is running",
  "errorCode": null,
  "timestamp": "2024-01-01T12:00:00"
}
```

---

## Data Transfer Objects (DTOs)

### CartItemDto
Represents an item in the shopping cart.

```json
{
  "itemId": 456,
  "quantity": 2,
  "itemName": "Soda",
  "itemDescription": "Refreshing cola drink",
  "itemImageUrl": "https://example.com/soda.jpg",
  "itemCategory": 1,
  "unitPrice": 1.50,
  "totalAmount": 3.00
}
```

### VendingDashboardItemDto
Represents an item available in a vending machine.

```json
{
  "itemId": 456,
  "itemName": "Soda",
  "itemDescription": "Refreshing cola drink",
  "itemImageUrl": "https://example.com/soda.jpg",
  "itemCategory": 1,
  "quantity": 10,
  "price": 1.50
}
```

---

## Error Codes

| Error Code | Description |
|------------|-------------|
| `AUTH_FAILED` | Authentication failed due to invalid credentials |
| `CART_CREATE_FAILED` | Failed to create cart |
| `CART_UPDATE_FAILED` | Failed to update cart items |
| `CART_DELETE_FAILED` | Failed to delete cart items |
| `INVALID_REQUEST` | Request parameters are invalid |
| `INTERNAL_ERROR` | Internal server error occurred |

---

## Authentication

Most endpoints require JWT authentication. To authenticate:

1. Call `POST /auth/login` with valid credentials
2. Extract the JWT token from the response data
3. Include the token in the Authorization header for subsequent requests:
   ```
   Authorization: Bearer <your-jwt-token>
   ```

**Note**: The following endpoints do NOT require authentication:
- `POST /auth/login`
- `GET /auth/health`
- `POST /cart/create`
- `GET /cart`
- `POST /cart/items`
- `DELETE /cart/items`
- `POST /cart/checkout`
- `GET /dashboard/health`

---

## Usage Examples

### Complete Cart Flow

1. **Create a cart**:
```bash
curl -X POST http://localhost:8080/cart/create \
  -H "Content-Type: application/json" \
  -d '{"machineId": 1, "sessionId": "guest-123"}'
```

2. **Add items to cart**:
```bash
curl -X POST http://localhost:8080/cart/items \
  -H "Content-Type: application/json" \
  -d '{"sessionId": "guest-123", "items": [{"itemId": 456, "quantity": 2}]}'
```

3. **View cart**:
```bash
curl "http://localhost:8080/cart?sessionId=guest-123"
```

4. **Checkout**:
```bash
curl -X POST http://localhost:8080/cart/checkout \
  -H "Content-Type: application/json" \
  -d '{"sessionId": "guest-123", "paymentMode": "CREDIT_CARD"}'
```

### Get Vending Machine Items

```bash
curl -X GET http://localhost:8080/dashboard/machine/1 \
  -H "Authorization: Bearer <your-jwt-token>"
```

---

## Notes

- All monetary values are handled using `BigDecimal` for precision
- Session IDs are used for guest users, while user IDs are used for authenticated users
- The API supports both guest and authenticated user flows
- Error responses include specific error codes for programmatic handling
- All timestamps are in ISO 8601 format (UTC)
