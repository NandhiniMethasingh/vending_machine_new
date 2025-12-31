# Vending Machine Backend API Documentation

## Temporary User Management

### 1️⃣ Register Temporary User
**POST** `/api/v1/temp-user/register` - Creates temporary user session for vending machine access
**Status:** ✅ **WORKING**

**Request Payload:**
```json
{
  "name": "John",
  "email": "john@mail.com",
  "machineSerial": "VM-CHN-001"
}
```

**Response Payload:**
```json
{
  "sessionId": "sess_9f8a2c",
  "userType": "TEMP",
  "machineId": 12,
  "redirect": "/machines/12/products"
}
```

### 2️⃣ Validate Existing Session
**GET** `/api/v1/temp-user/validate/{sessionId}` - Checks if temp session exists for returning users
**Status:** ✅ **WORKING**

**Response Payload:**
```json
{
  "valid": true,
  "name": "John",
  "sessionId": "sess_9f8a2c"
}
```

---

## Product Catalog

### 3️⃣ Get Machine Product Catalog
**GET** `/api/v1/machines/{machineId}/products` - Returns available products with pricing and inventory
**Status:** ✅ **WORKING**

**Response Payload:**
```json
{
  "products": [
    {
      "slotId": 3,
      "itemId": 3,
      "itemName": "Cola Drink",
      "itemDescription": "330ml cola carbonated drink",
      "itemImageUrl": "https://example.com/images/cola_330ml.png",
      "price": 25.00,
      "availableQty": 6
    },
    {
      "slotId": 4,
      "itemId": 4,
      "itemName": "Chocolate Bar",
      "itemDescription": "Milk chocolate bar - 100g",
      "itemImageUrl": "https://example.com/images/chocolate_100g.png",
      "price": 40.00,
      "availableQty": 4
    }
  ]
}
```

---

## Cart Lifecycle Management

### 4️⃣ Initialize Shopping Cart
**POST** `/api/v1/cart/init` - Creates new cart bound to session and machine
**Status:** ✅ **WORKING**

**Request Payload:**
```json
{
  "sessionId": "sess_eed1cdce",
  "machineId": 1
}
```

**Response Payload:**
```json
{
  "cartId": 5,
  "sessionId": "sess_eed1cdce",
  "machineId": 1,
  "status": "CREATED"
}
```

### 5️⃣ Add Items to Cart
**POST** `/api/v1/cart/items/add` - Adds items with dynamic pricing to cart
**Status:** ✅ **WORKING**

**Request Payload:**
```json
{
  "cartId": 5,
  "itemId": 3,
  "quantity": 2
}
```

**Response Payload:**
```json
{
  "cartId": 5,
  "sessionId": "sess_eed1cdce",
  "machineId": 1,
  "totalPieces": 2,
  "totalAmount": 50.00,
  "status": "FILLED",
  "items": [
    {
      "itemId": 3,
      "itemName": "Cola Drink",
      "quantity": 2,
      "unitPrice": 25.00,
      "totalAmount": 50.00
    }
  ]
}
```

### 6️⃣ View Cart Contents
**GET** `/api/v1/cart/{cartId}` - Returns complete cart with items and totals
**Status:** ✅ **WORKING**

**Response Payload:**
```json
{
  "cartId": 6,
  "sessionId": "sess_ff3bbc19",
  "machineId": 1,
  "totalPieces": 3,
  "totalAmount": 90.00,
  "status": "FILLED",
  "items": [
    {
      "itemId": 3,
      "itemName": "Cola Drink",
      "quantity": 2,
      "unitPrice": 25.00,
      "totalAmount": 50.00
    },
    {
      "itemId": 4,
      "itemName": "Chocolate Bar",
      "quantity": 1,
      "unitPrice": 40.00,
      "totalAmount": 40.00
    }
  ]
}
```

---

## Database Integration

### Tables Involved:
- **tb_temp_users** - Temporary user sessions
- **tb_vending_machines** - Machine configuration
- **tb_machine_slots** - Slot assignments
- **tb_items** - Product catalog
- **tb_rate_card_master** - Dynamic pricing
- **tb_vm_inventory_master** - Stock levels
- **tb_cart** - Shopping cart headers
- **tb_cart_items** - Shopping cart line items

### Key Features:
- **Session Management**: User-scoped temporary sessions
- **Machine Binding**: Session → Cart → Machine integrity
- **Dynamic Pricing**: Real-time price lookup from rate cards
- **Inventory Integration**: Live stock availability
- **Transaction Safety**: ACID compliance for cart operations

---

## Complete Flow Example

1. **QR Scan** → `POST /api/v1/temp-user/register` → Session created
2. **Product Catalog** → `GET /api/v1/machines/1/products` → Available items
3. **Cart Init** → `POST /api/v1/cart/init` → Cart bound to session
4. **Add Items** → `POST /api/v1/cart/items/add` → Items with pricing
5. **View Cart** → `GET /api/v1/cart/{cartId}` → Complete order summary

---

## Error Handling

- **400 Bad Request**: Validation errors, invalid data
- **404 Not Found**: Cart not found
- **500 Internal Server Error**: Database or system errors

All endpoints include comprehensive validation and error responses with detailed messages.
