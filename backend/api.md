# Vending Machine Backend API Documentation

## API Endpoints

### 1. Register Temporary User
**Endpoint:** `POST /api/v1/temp-user/register`

**Description:** Registers a new temporary user or returns existing session if user already exists based on device ID or email.

**Input Payload:**
```json
{
  "name": "string",
  "email": "string",
  "mobile": "string",
  "deviceId": "string"
}
```

**Output Payload:**
```json
{
  "sessionId": "string",
  "name": "string",
  "message": "string",
  "requiresMachineAccess": "boolean"
}
```

---

### 2. Validate User Session
**Endpoint:** `GET /api/v1/temp-user/validate/{sessionId}`

**Description:** Validates if a user session is still active and returns user information.

**Input Payload:** None (sessionId in path)

**Output Payload:**
```json
{
  "sessionId": "string",
  "name": "string",
  "email": "string",
  "mobile": "string",
  "deviceId": "string",
  "valid": "boolean"
}
```

---

### 3. Get User by Device ID
**Endpoint:** `GET /api/v1/temp-user/device/{deviceId}`

**Description:** Retrieves user information based on device ID.

**Input Payload:** None (deviceId in path)

**Output Payload:**
```json
{
  "sessionId": "string",
  "name": "string",
  "email": "string",
  "mobile": "string",
  "deviceId": "string"
}
```

---

### 4. Get Machine Details (Public)
**Endpoint:** `GET /api/v1/public/machine/{secretCode}`

**Description:** Retrieves vending machine details and available products without requiring user authentication.

**Input Payload:** None (secretCode in path)

**Output Payload:**
```json
{
  "machineId": "integer",
  "serialNumber": "string",
  "location": "string",
  "status": "string",
  "products": [
    {
      "productId": "integer",
      "name": "string",
      "description": "string",
      "price": "decimal",
      "imageUrl": "string",
      "stock": "integer"
    }
  ]
}
```

---

### 5. Get Machine Details (With Session)
**Endpoint:** `GET /api/v1/public/machine/{secretCode}/with-session/{sessionId}`

**Description:** Retrieves vending machine details and available products along with user's cart information.

**Input Payload:** None (secretCode and sessionId in path)

**Output Payload:**
```json
{
  "machineId": "integer",
  "serialNumber": "string",
  "location": "string",
  "status": "string",
  "products": [
    {
      "productId": "integer",
      "name": "string",
      "description": "string",
      "price": "decimal",
      "imageUrl": "string",
      "stock": "integer"
    }
  ],
  "user": {
    "sessionId": "string",
    "name": "string"
  },
  "cart": {
    "cartId": "integer",
    "totalPieces": "integer",
    "totalAmount": "decimal",
    "status": "string"
  }
}
```

---

### 6. Add Item to Cart
**Endpoint:** `POST /api/v1/cart/add`

**Description:** Adds an item to the user's cart or updates quantity if item already exists.

**Input Payload:**
```json
{
  "sessionId": "string",
  "machineId": "integer",
  "itemId": "integer",
  "quantity": "integer",
  "unitPrice": "decimal",
  "taxRate": "decimal"
}
```

**Output Payload:**
```json
{
  "cartId": "integer",
  "totalPieces": "integer",
  "totalAmount": "decimal",
  "status": "string",
  "items": [
    {
      "cartItemId": "integer",
      "itemId": "integer",
      "quantity": "integer",
      "unitPrice": "decimal",
      "taxRate": "decimal",
      "totalAmount": "decimal"
    }
  ]
}
```

---

### 7. Get Cart by Session
**Endpoint:** `GET /api/v1/cart/session/{sessionId}`

**Description:** Retrieves the user's active cart with all items.

**Input Payload:** None (sessionId in path)

**Output Payload:**
```json
{
  "cartId": "integer",
  "totalPieces": "integer",
  "totalAmount": "decimal",
  "status": "string",
  "items": [
    {
      "cartItemId": "integer",
      "itemId": "integer",
      "quantity": "integer",
      "unitPrice": "decimal",
      "taxRate": "decimal",
      "totalAmount": "decimal"
    }
  ]
}
```

---

### 8. Remove Item from Cart
**Endpoint:** `DELETE /api/v1/cart/{cartId}/item/{itemId}`

**Description:** Removes a specific item from the user's cart and updates totals.

**Input Payload:** None (cartId and itemId in path)

**Output Payload:** HTTP 200 OK (no body)

---

### 9. Clear Cart
**Endpoint:** `DELETE /api/v1/cart/{cartId}/clear`

**Description:** Removes all items from the user's cart and resets totals.

**Input Payload:** None (cartId in path)

**Output Payload:** HTTP 200 OK (no body)

---

## Business Logic Flow

### 1. User Registration and Session Management
- User opens the vending machine application
- Application registers the user with device information
- System creates a temporary user session
- Session ID is used for all subsequent API calls

### 2. Machine Selection and Product Browsing
- User selects or is assigned to a specific vending machine
- System retrieves machine details and available products
- User can browse products without authentication (public endpoint)
- With valid session, user also sees their current cart status

### 3. Cart Management
- User adds products to cart
- System validates session and creates/updates cart
- Cart totals are automatically calculated including taxes
- User can modify quantities, remove items, or clear cart

### 4. Data Persistence
- All cart operations are persisted in database
- Session validation ensures data security
- Cart state is maintained across user sessions

---

## API Endpoint Sequence by Business Logic

### Initial User Flow:
1. `POST /api/v1/temp-user/register` - Register user and get session
2. `GET /api/v1/public/machine/{secretCode}/with-session/{sessionId}` - Get machine details with cart info

### Product Selection Flow:
3. `GET /api/v1/public/machine/{secretCode}` - Browse products (optional)
4. `POST /api/v1/cart/add` - Add selected items to cart
5. `GET /api/v1/cart/session/{sessionId}` - View updated cart

### Cart Management Flow:
6. `POST /api/v1/cart/add` - Add more items or update quantities
7. `DELETE /api/v1/cart/{cartId}/item/{itemId}` - Remove specific items
8. `DELETE /api/v1/cart/{cartId}/clear` - Clear entire cart
9. `GET /api/v1/cart/session/{sessionId}` - View final cart state

### Session Validation Flow:
- Any endpoint requiring session validation will call:
  `GET /api/v1/temp-user/validate/{sessionId}` internally

### Error Recovery Flow:
- If session expires: Return to step 1
- If machine not found: Return to machine selection
- If cart operations fail: Retry with validation

---

## Database Impact Summary

### Tables Affected:
- **tb_temp_users**: User registration and session management
- **tb_cart**: Cart creation and total updates
- **tb_cart_items**: Individual cart item operations
- **tb_vending_machines**: Machine details retrieval
- **tb_items**: Product information retrieval

### Transaction Management:
- All cart operations are wrapped in database transactions
- Session validation ensures data consistency
- Cart totals are recalculated on each operation

### Security Considerations:
- Session validation on all protected endpoints
- Input validation for all payloads
- Cart ownership verification for cart operations
- Proper error handling without exposing sensitive data
