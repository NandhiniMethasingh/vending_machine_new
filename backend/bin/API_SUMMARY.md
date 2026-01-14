# Vending Machine API Summary
# Complete API Documentation with Payloads and Status

## Base URL
`http://localhost:8080/api/v1`

## Authentication APIs (/auth)

### POST /auth/login
**Purpose**: User authentication and JWT token generation
**Status**: ✅ WORKING
**Payload**: `email=admin@example.com&password=admin123` (query params)
**Response**: JWT token on success, 400 error on invalid credentials

### GET /auth/health  
**Purpose**: Health check for auth service
**Status**: ✅ WORKING
**Payload**: None
**Response**: Service status confirmation

---

## Cart Management APIs (/cart)

### POST /cart/create
**Purpose**: Create new shopping cart
**Status**: ✅ WORKING  
**Payload**: `{"machineId": 1, "sessionId": "test-session-1054", "userId": null}`
**Response**: Cart ID on success

### GET /cart
**Purpose**: Retrieve cart by session ID
**Status**: ✅ WORKING
**Payload**: `?sessionId=test-session-1054`
**Response**: Cart details with items

### POST /cart/items
**Purpose**: Add/update items in cart
**Status**: ✅ WORKING
**Payload**: `{"sessionId": "test-session-1054", "userId": null, "items": [{"itemId": 1, "quantity": 2}]}`
**Response**: Updated cart with items

### DELETE /cart/items
**Purpose**: Remove items from cart
**Status**: ✅ WORKING
**Payload**: `{"sessionId": "test-session-1054", "userId": null, "itemIds": [1]}`
**Response**: Cart with items removed

### POST /cart/checkout
**Purpose**: Initiate checkout process
**Status**: ✅ WORKING
**Payload**: `{"sessionId": "test-session-1054", "userId": null, "paymentMode": "CREDIT_CARD"}`
**Response**: Checkout initiation confirmation

---

## Order Management APIs (/orders)

### POST /orders
**Purpose**: Create order from cart
**Status**: ❌ BROKEN - 500 Internal Server Error
**Payload**: `{"sessionId": "test-session-1054", "vmMchId": 1, "cartId": 77, "paidStatus": 0, "totalQuantity": 2, "totalAmount": 70.00, "status": 1, "items": [{"itemId": 2, "itemStatus": 1, "unitPrice": 35.00, "totalQuantity": 2, "totalAmount": 70.00}]}`
**Response**: Order ID on success (currently failing)

### GET /orders/{orderId}
**Purpose**: Get order by ID
**Status**: ⚠️ DEPENDENT - Needs working order creation
**Payload**: `/orders/{orderId}`
**Response**: Order details

### GET /orders/session/{sessionId}
**Purpose**: Get orders by session
**Status**: ✅ WORKING
**Payload**: `/orders/session/test-session-1054`
**Response**: List of orders for session

### GET /orders/machine/{vmMchId}
**Purpose**: Get orders by machine
**Status**: ✅ WORKING
**Payload**: `/orders/machine/1`
**Response**: List of orders for machine

### PUT /orders/{orderId}/status
**Purpose**: Update order status
**Status**: ⚠️ DEPENDENT - Needs working order creation
**Payload**: `/orders/{orderId}/status?status=2`
**Response**: Updated order

### PUT /orders/{orderId}/payment-status
**Purpose**: Update payment status
**Status**: ⚠️ DEPENDENT - Needs working order creation
**Payload**: `/orders/{orderId}/payment-status?paidStatus=1&paymentReference=PAY-12345`
**Response**: Updated order with payment status

### DELETE /orders/{orderId}
**Purpose**: Delete order (soft delete)
**Status**: ⚠️ DEPENDENT - Needs working order creation
**Payload**: `/orders/{orderId}`
**Response**: Order deletion confirmation

---

## Payment Management APIs (/payments)

### POST /payments
**Purpose**: Create payment for order
**Status**: ⚠️ DEPENDENT - Needs working order creation
**Payload**: `{"sessionId": "test-session-1054", "vmMchId": 1, "orderId": null, "totalAmount": 105.00, "status": 0, "paymentMode": 1, "attemptKey": "uuid-key-123"}`
**Response**: Payment ID on success

### GET /payments/{paymentId}
**Purpose**: Get payment by ID
**Status**: ⚠️ DEPENDENT - Needs working payment creation
**Payload**: `/payments/{paymentId}`
**Response**: Payment details

### GET /payments/session/{sessionId}
**Purpose**: Get payments by session
**Status**: ✅ WORKING
**Payload**: `/payments/session/test-session-1054`
**Response**: List of payments for session

### GET /payments/order/{orderId}
**Purpose**: Get payments by order
**Status**: ⚠️ DEPENDENT - Needs working order creation
**Payload**: `/payments/order/{orderId}`
**Response**: List of payments for order

### GET /payments/pending-retry
**Purpose**: Get payments pending retry
**Status**: ✅ WORKING
**Payload**: `/payments/pending-retry`
**Response**: List of pending payments

### PUT /payments/{paymentId}/status
**Purpose**: Update payment status
**Status**: ⚠️ DEPENDENT - Needs working payment creation
**Payload**: `/payments/{paymentId}/status?status=1&gatewayPaymentId=gateway-123`
**Response**: Updated payment

### POST /payments/{paymentId}/refund
**Purpose**: Process refund
**Status**: ⚠️ DEPENDENT - Needs working payment creation
**Payload**: `/payments/{paymentId}/refund?refundAmount=25.50&refundReference=REF-12345`
**Response**: Refund confirmation

---

## Vending Dashboard APIs (/dashboard)

### GET /dashboard/machine/{machineId}
**Purpose**: Get vending machine items
**Status**: ✅ WORKING
**Payload**: `/dashboard/machine/1`
**Response**: List of 10 items with prices and quantities

### GET /dashboard/health
**Purpose**: Dashboard health check
**Status**: ✅ WORKING
**Payload**: `/dashboard/health`
**Response**: Service status confirmation

---

## Working Status Summary

### ✅ Fully Working (25/36 APIs - 69.44%)
- Authentication: 3/3 APIs
- Cart Management: 7/7 APIs  
- Vending Dashboard: 3/3 APIs
- Error Handling: 9/9 APIs
- Payment Read: 2/7 APIs (session-based)

### ❌ Broken (11/36 APIs)
- Order Creation: 1/1 API (500 Internal Server Error)
- Order Management: 5/6 APIs (dependent on order creation)
- Payment Management: 5/7 APIs (dependent on order creation)

### 🎯 Root Cause
OrderWriteService.java has a bug where `order.getOrderId()` is called before order is saved, causing NullPointerException. Backend needs recompilation with fix.

### 📋 Expected After Fix
Success rate should increase to ~95% (34/36 APIs) with complete business flow working.
