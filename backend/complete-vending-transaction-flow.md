# Complete Vending Machine Transaction Flow Documentation

## Overview
This document outlines the end-to-end vending machine transaction flow, covering both guest and authenticated user journeys from dashboard browsing to item dispensing.

## User Journey Types

### Guest User Flow
- Uses `guest_session_id` (UUID) for cart identification
- No authentication required
- Cart persists during session
- Payment processed as guest transaction

### Authenticated User Flow
- Uses `user_id` along with session for cart identification
- JWT token-based authentication
- Cart associated with user account
- Payment processed with user details

---

## 1. Vending Dashboard API

### API: GET /dashboard/machine/{machineId}
**Purpose**: Retrieve all available items with pricing and inventory for a specific vending machine

**Request**:
```http
GET /dashboard/machine/1
Authorization: Bearer {jwt_token} (optional for guest)
```

**Response**:
```json
{
  "success": true,
  "message": "Items retrieved successfully",
  "data": {
    "machineId": 1,
    "items": [
      {
        "itemId": 101,
        "itemName": "Coca Cola",
        "itemDescription": "Refreshing cola drink",
        "itemImageUrl": "https://example.com/images/cola.jpg",
        "itemCategory": 1,
        "quantity": 15,
        "price": 35.00
      }
    ]
  }
}
```

**DB Tables Involved**:
- `tb_vm_row_item` - Machine-item mapping
- `tb_items_mtr` - Item catalog
- `tb_vm_row_stock` - Current inventory
- `tb_vm_location_mapping` - Machine location
- `tb_rate_card_mtr` - Location-based pricing

**Field-Level Operations**:
```sql
SELECT i.item_id, i.item_name, i.item_description, i.item_image_url, 
       i.item_category, COALESCE(s.vms_quantity, 0) as quantity,
       COALESCE(rc.rcm_item_price, 0.00) as price
FROM tb_vm_row_item vmi
JOIN tb_items_mtr i ON vmi.vmi_item_id = i.item_id
LEFT JOIN tb_vm_row_stock s ON vmi.vmi_id = s.vms_vmi_id
LEFT JOIN tb_vm_location_mapping vlm ON vmi.vmi_vm_mch_id = vlm.vm_loc_vm_mch_id
LEFT JOIN tb_rate_card_mtr rc ON i.item_id = rcm_item_id 
    AND vlm.vm_loc_vm_location_id = rcm_vm_location_id
    AND rcm_status = 1
    AND CURRENT_DATE BETWEEN rcm_effective_date_from AND COALESCE(rcm_effective_date_to, '9999-12-31')
WHERE vmi.vmi_vm_mch_id = ? AND vmi.vmi_status = 1 AND i.item_status = 1
```

---

## 2. Cart Operations

### 2.1 Create Cart

### API: POST /cart/create
**Purpose**: Creates new cart for guest or authenticated user

**Request**:
```json
{
  "sessionId": "uuid-session-123",
  "machineId": 1
}
```

**Response**:
```json
{
  "success": true,
  "message": "Cart created successfully",
  "data": {
    "cartId": 45,
    "sessionId": "uuid-session-123",
    "machineId": 1,
    "items": [],
    "totalPieces": 0,
    "totalAmount": 0.00
  }
}
```

**DB Tables Involved**: `tb_cart`

**Field-Level Updates**:
```sql
INSERT INTO tb_cart (crt_session_id, crt_vm_mch_id, crt_status, crt_total_pieces, crt_total_amount)
VALUES ('uuid-session-123', 1, 1, 0, 0.00);

-- Before: No record
-- After: 
-- crt_id = 45, crt_session_id = 'uuid-session-123', crt_vm_mch_id = 1,
-- crt_status = 1 (ACTIVE), crt_total_pieces = 0, crt_total_amount = 0.00
```

### 2.2 Add Items to Cart

### API: POST /cart/items
**Purpose**: Add or update multiple items in cart

**Request**:
```json
{
  "sessionId": "uuid-session-123",
  "items": [
    {
      "itemId": 101,
      "quantity": 2
    },
    {
      "itemId": 102,
      "quantity": 1
    }
  ]
}
```

**Response**:
```json
{
  "success": true,
  "message": "Cart updated successfully",
  "data": {
    "cartId": 45,
    "sessionId": "uuid-session-123",
    "machineId": 1,
    "items": [
      {
        "itemId": 101,
        "quantity": 2,
        "itemName": "Coca Cola",
        "unitPrice": 35.00,
        "totalAmount": 70.00
      }
    ],
    "totalPieces": 3,
    "totalAmount": 105.00
  }
}
```

**DB Tables Involved**: `tb_cart`, `tb_cart_items`

**Field-Level Updates**:

**For New Item**:
```sql
INSERT INTO tb_cart_items (cit_cart_id, cit_item_id, cit_quantity, cit_unit_price, cit_status, cit_total_amount)
VALUES (45, 101, 2, 35.00, 1, 70.00);

-- Before: No record for item 101 in cart 45
-- After: cit_id = auto, cit_cart_id = 45, cit_item_id = 101, cit_quantity = 2, 
-- cit_unit_price = 35.00, cit_status = 1 (ACTIVE), cit_total_amount = 70.00
```

**For Existing Item (Quantity Update)**:
```sql
UPDATE tb_cart_items 
SET cit_quantity = 3, cit_total_amount = 105.00, cit_updated_on = NOW()
WHERE cit_cart_id = 45 AND cit_item_id = 101 AND cit_status = 1;

-- Before: cit_quantity = 2, cit_total_amount = 70.00
-- After: cit_quantity = 3, cit_total_amount = 105.00
```

**Cart Totals Update**:
```sql
UPDATE tb_cart 
SET crt_total_pieces = 3, crt_total_amount = 105.00, crt_updated_on = NOW()
WHERE crt_id = 45;

-- Before: crt_total_pieces = 0, crt_total_amount = 0.00
-- After: crt_total_pieces = 3, crt_total_amount = 105.00
```

### 2.3 Remove Items from Cart

### API: DELETE /cart/items
**Purpose**: Remove specific items from cart

**Request**:
```json
{
  "sessionId": "uuid-session-123",
  "itemIds": [101]
}
```

**Response**:
```json
{
  "success": true,
  "message": "Items removed successfully",
  "data": {
    "cartId": 45,
    "sessionId": "uuid-session-123",
    "machineId": 1,
    "items": [],
    "totalPieces": 0,
    "totalAmount": 0.00
  }
}
```

**DB Tables Involved**: `tb_cart_items`, `tb_cart`

**Field-Level Updates**:
```sql
DELETE FROM tb_cart_items 
WHERE cit_cart_id = 45 AND cit_item_id = 101 AND cit_status = 1;

-- Before: Record exists for item 101 in cart 45
-- After: Record deleted

UPDATE tb_cart 
SET crt_total_pieces = 0, crt_total_amount = 0.00, crt_updated_on = NOW()
WHERE crt_id = 45;

-- Before: crt_total_pieces = 3, crt_total_amount = 105.00
-- After: crt_total_pieces = 0, crt_total_amount = 0.00
```

### 2.4 Get Cart Details

### API: GET /cart
**Purpose**: Retrieve current cart details

**Request**:
```http
GET /cart?sessionId=uuid-session-123
Authorization: Bearer {jwt_token} (optional)
```

**Response**:
```json
{
  "success": true,
  "message": "Cart retrieved successfully",
  "data": {
    "cartId": 45,
    "sessionId": "uuid-session-123",
    "machineId": 1,
    "items": [
      {
        "itemId": 101,
        "quantity": 2,
        "itemName": "Coca Cola",
        "itemDescription": "Refreshing cola drink",
        "itemImageUrl": "https://example.com/images/cola.jpg",
        "itemCategory": 1,
        "unitPrice": 35.00,
        "totalAmount": 70.00
      }
    ],
    "totalPieces": 2,
    "totalAmount": 70.00
  }
}
```

**DB Tables Involved**: `tb_cart`, `tb_cart_items`

**Field-Level Operations**:
```sql
SELECT c.crt_id, c.crt_session_id, c.crt_vm_mch_id, c.crt_total_pieces, c.crt_total_amount
FROM tb_cart c
WHERE c.crt_session_id = 'uuid-session-123' AND c.crt_status = 1;

SELECT ci.cit_item_id, ci.cit_quantity, ci.cit_unit_price, ci.cit_total_amount
FROM tb_cart_items ci
WHERE ci.cit_cart_id = 45 AND ci.cit_status = 1;
```

---

## 3. Payment Processing

### 3.1 Checkout and Payment Initiation

### API: POST /cart/checkout
**Purpose**: Convert cart to order and initiate payment

**Request**:
```json
{
  "sessionId": "uuid-session-123",
  "userId": 789,
  "paymentMode": "UPI"
}
```

**Response**:
```json
{
  "success": true,
  "message": "Checkout initiated successfully",
  "data": "https://payment.gateway/pay/ORD-A1B2C3D4"
}
```

**DB Tables Involved**: `tb_cart`, `tb_cart_items`, `tb_orders`, `tb_order_items`, `tb_payments`

**Field-Level Updates**:

**Step 1: Create Order**
```sql
INSERT INTO tb_orders (
    ord_session_id, ord_vm_mch_id, ord_cart_id, ord_paid_status,
    ord_total_quantity, ord_total_amount, ord_status
) VALUES (
    'uuid-session-123', 1, 45, 
    (SELECT cl_id FROM tb_code_list WHERE cl_group = 'PAYMENT_STATUS' AND cl_value = 0), -- PENDING
    2, 70.00,
    (SELECT cl_id FROM tb_code_list WHERE cl_group = 'ORDER_STATUS' AND cl_value = 1) -- CREATED
);

-- Before: No order record
-- After: ord_id = auto, ord_session_id = 'uuid-session-123', ord_vm_mch_id = 1,
-- ord_cart_id = 45, ord_paid_status = 0 (PENDING), ord_total_quantity = 2,
-- ord_total_amount = 70.00, ord_status = 1 (CREATED)
```

**Step 2: Create Order Items**
```sql
INSERT INTO tb_order_items (
    oit_order_id, oit_item_id, oit_item_status, 
    oit_unit_price, oit_total_quantity, oit_total_amount
)
SELECT {new_order_id}, cit_item_id, 
       (SELECT cl_id FROM tb_code_list WHERE cl_group = 'ITEM_STATUS' AND cl_value = 1), -- ACTIVE
       cit_unit_price, cit_quantity, cit_total_amount
FROM tb_cart_items 
WHERE cit_cart_id = 45 AND cit_status = 1;

-- Before: No order items
-- After: oit_id = auto, oit_order_id = {new_order_id}, oit_item_id = 101,
-- oit_item_status = 1 (ACTIVE), oit_unit_price = 35.00, oit_total_quantity = 2,
-- oit_total_amount = 70.00
```

**Step 3: Lock Cart**
```sql
UPDATE tb_cart 
SET crt_status = 2, -- CONVERTED_TO_ORDER
    crt_updated_on = NOW()
WHERE crt_id = 45;

-- Before: crt_status = 1 (ACTIVE)
-- After: crt_status = 2 (CONVERTED_TO_ORDER)
```

**Step 4: Create Payment Record**
```sql
INSERT INTO tb_payments (
    pay_session_id, pay_vm_mch_id, pay_order_id, pay_total_amount,
    pay_status, pay_payment_mode, pay_attempt_key, pay_initiated_at
) VALUES (
    'uuid-session-123', 1, {new_order_id}, 70.00,
    (SELECT cl_id FROM tb_code_list WHERE cl_group = 'PAYMENT_STATUS' AND cl_value = 1), -- INITIATED
    (SELECT cl_id FROM tb_code_list WHERE cl_group = 'PAYMENT_MODE' AND cl_value = 1), -- UPI
    UUID(), NOW()
);

-- Before: No payment record
-- After: pay_id = auto, pay_session_id = 'uuid-session-123', pay_vm_mch_id = 1,
-- pay_order_id = {new_order_id}, pay_total_amount = 70.00, pay_status = 1 (INITIATED),
-- pay_payment_mode = 1 (UPI), pay_attempt_key = UUID, pay_initiated_at = NOW()
```

### 3.2 Payment Gateway Integration

**Payment Request to Simulator**:
```http
POST http://localhost:8081/api/v1/payment/process
Content-Type: application/json

{
  "orderId": "ORD-A1B2C3D4",
  "amount": 70.00,
  "currency": "INR",
  "paymentMethod": "upi",
  "customerEmail": "user@example.com",
  "description": "Vending Machine Purchase"
}
```

**Payment Response (Success)**:
```json
{
  "paymentId": "PAY_1767842721591_5ab6ace8",
  "orderId": "ORD-A1B2C3D4",
  "success": true,
  "message": "Payment processed successfully",
  "status": "SUCCESS",
  "processedAt": "2026-01-08T08:55:21Z",
  "transactionId": "TXN123456789",
  "gatewayResponse": "Payment approved"
}
```

**Payment Response (Failure)**:
```json
{
  "paymentId": "PAY_1767845439360_b8ffd173",
  "orderId": "ORD-A1B2C3D4",
  "success": false,
  "message": "Payment rejected by user",
  "status": "FAILED",
  "processedAt": "2026-01-08T08:55:30Z",
  "gatewayResponse": "User cancelled payment"
}
```

### 3.3 Payment Response Handling

**Success Path DB Updates**:
```sql
UPDATE tb_payments 
SET pay_status = 2, -- SUCCESS
    pay_gateway_payment_id = 'PAY_1767842721591_5ab6ace8',
    pay_gateway_response = '{"success": true, "message": "Payment processed successfully"}',
    pay_completed_at = NOW(),
    pay_last_verified_at = NOW()
WHERE pay_order_id = {order_id};

UPDATE tb_orders 
SET ord_paid_status = 2, -- PAID
    ord_payment_reference = 'PAY_1767842721591_5ab6ace8',
    ord_status = 2, -- CONFIRMED
    ord_updated_on = NOW()
WHERE ord_id = {order_id};
```

**Failure Path DB Updates**:
```sql
UPDATE tb_payments 
SET pay_status = 3, -- FAILED
    pay_gateway_response = '{"success": false, "message": "Payment rejected by user"}',
    pay_failure_reason = 'User cancelled payment',
    pay_completed_at = NOW()
WHERE pay_order_id = {order_id};

UPDATE tb_orders 
SET ord_paid_status = 3, -- FAILED
    ord_status = 5, -- CANCELLED
    ord_updated_on = NOW()
WHERE ord_id = {order_id};

-- Reactivate cart for retry
UPDATE tb_cart 
SET crt_status = 1, -- ACTIVE
    crt_updated_on = NOW()
WHERE crt_id = 45;
```

---

## 4. Item Dispensing (Post Payment Success)

### 4.1 Dispense Request to Machine Controller

**API Call to Hardware Controller**:
```http
POST http://localhost:8080/dispense
Content-Type: application/json

{
  "device_id": "vm_01",
  "dispense": [
    {
      "slot_id": 1,
      "quantity": 2
    },
    {
      "slot_id": 2,
      "quantity": 1
    }
  ]
}
```

**Payload Generation Logic**:
```sql
-- Convert order items to dispense payload
SELECT vmi.vmi_row_id as slot_id, oi.oit_total_quantity as quantity
FROM tb_order_items oi
JOIN tb_vm_row_item vmi ON oi.oit_item_id = vmi.vmi_item_id
WHERE oi.oit_order_id = {order_id} AND vmi.vmi_vm_mch_id = 1;
```

**Dispense Response (Success)**:
```json
{
  "success": true,
  "dispensed": [
    {
      "slot_id": 1,
      "quantity": 2,
      "status": "SUCCESS"
    },
    {
      "slot_id": 2,
      "quantity": 1,
      "status": "SUCCESS"
    }
  ]
}
```

### 4.2 Post-Dispense Database Updates

**DB Tables Involved**: `tb_fulfillment`, `tb_fulfillment_items`, `tb_dispense_logs`, `tb_vm_row_stock`

**Step 1: Create Fulfillment Record**
```sql
INSERT INTO tb_fulfillment (
    ffl_order_id, ffl_vm_mch_id, ffl_status, ffl_initiated_at
) VALUES ({order_id}, 1, 1, NOW()); -- INITIATED

-- Before: No fulfillment record
-- After: ffl_id = auto, ffl_order_id = {order_id}, ffl_vm_mch_id = 1,
-- ffl_status = 1 (INITIATED), ffl_initiated_at = NOW()
```

**Step 2: Create Fulfillment Items**
```sql
INSERT INTO tb_fulfillment_items (
    ffli_ffl_id, ffli_vm_mch_id, ffli_row_id, ffli_item_id,
    ffli_quantity, ffli_requested_qty, ffli_delivered_qty
)
SELECT {new_fulfillment_id}, 1, vmi.vmi_row_id, oi.oit_item_id,
       oi.oit_total_quantity, oi.oit_total_quantity, oi.oit_total_quantity
FROM tb_order_items oi
JOIN tb_vm_row_item vmi ON oi.oit_item_id = vmi.vmi_item_id
WHERE oi.oit_order_id = {order_id} AND vmi.vmi_vm_mch_id = 1;

-- Before: No fulfillment items
-- After: ffli_id = auto, ffli_ffl_id = {new_fulfillment_id}, ffli_vm_mch_id = 1,
-- ffli_row_id = 1, ffli_item_id = 101, ffli_quantity = 2, ffli_requested_qty = 2,
-- ffli_delivered_qty = 2
```

**Step 3: Update Inventory**
```sql
UPDATE tb_vm_row_stock vms
JOIN tb_vm_row_item vmi ON vms.vms_vmi_id = vmi.vmi_id
SET vms.vms_quantity = vms.vms_quantity - 2,
    vms.vms_last_dispense_date = NOW(),
    vms.vms_updated_on = NOW()
WHERE vmi.vmi_vm_mch_id = 1 AND vmi.vmi_item_id = 101;

-- Before: vms_quantity = 15
-- After: vms_quantity = 13, vms_last_dispense_date = NOW()
```

**Step 4: Create Dispense Logs**
```sql
INSERT INTO tb_dispense_logs (
    dsp_order_id, dsp_row_id, dsp_vm_mch_id, 
    dsp_quantity, dsp_status
)
SELECT {order_id}, vmi.vmi_row_id, vmi.vmi_vm_mch_id, 
       oi.oit_total_quantity,
       (SELECT cl_id FROM tb_code_list WHERE cl_group = 'DISPENSE_STATUS' AND cl_value = 1) -- SUCCESS
FROM tb_order_items oi
JOIN tb_vm_row_item vmi ON oi.oit_item_id = vmi.vmi_item_id 
                        AND vmi.vmi_vm_mch_id = 1
WHERE oi.oit_order_id = {order_id};

-- Before: No dispense logs
-- After: dsp_id = auto, dsp_order_id = {order_id}, dsp_row_id = 1,
-- dsp_vm_mch_id = 1, dsp_quantity = 2, dsp_status = 1 (SUCCESS)
```

**Step 5: Complete Fulfillment**
```sql
UPDATE tb_fulfillment 
SET ffl_status = 2, -- COMPLETED
    ffl_completed_at = NOW(),
    ffl_updated_on = NOW()
WHERE ffl_id = {fulfillment_id};

UPDATE tb_orders 
SET ord_status = 4, -- COMPLETED
    ord_updated_on = NOW()
WHERE ord_id = {order_id};
```

---

## 5. Error Handling and Edge Cases

### 5.1 Inventory Validation
- **Scenario**: Item out of stock during checkout
- **Handling**: Return error, prevent order creation
- **DB Check**: `tb_vm_row_stock.vms_quantity >= requested_quantity`

### 5.2 Payment Timeout
- **Scenario**: Payment gateway doesn't respond
- **Handling**: Retry logic with exponential backoff
- **DB Updates**: `tb_payments.pay_retry_count`, `tb_payments.pay_next_retry_at`

### 5.3 Dispense Failure
- **Scenario**: Machine fails to dispense item
- **Handling**: Create refund order, log failure
- **DB Updates**: `tb_dispense_logs` with FAILED status, `tb_payments` refund record

### 5.4 Concurrent Cart Access
- **Scenario**: Multiple requests to same cart
- **Handling**: Database row-level locking during updates
- **DB Mechanism**: `SELECT ... FOR UPDATE` during cart operations

### 5.5 Session Expiry
- **Scenario**: Guest session expires
- **Handling**: Auto-abandon cart after timeout
- **DB Updates**: `tb_cart.crt_status = 3` (ABANDONED)

---

## 6. Transaction Summary

### Complete Success Flow
1. **Dashboard** → Load items from `tb_vm_row_item`, `tb_items_mtr`, `tb_vm_row_stock`
2. **Cart Create** → Insert into `tb_cart`
3. **Add Items** → Insert/update `tb_cart_items`, update `tb_cart` totals
4. **Checkout** → Create `tb_orders`, `tb_order_items`, lock cart
5. **Payment** → Create `tb_payments`, call gateway, update status
6. **Dispense** → Create `tb_fulfillment`, update inventory, log dispensing
7. **Complete** → Mark order as completed

### Failure Recovery Points
- **Cart Level**: Can retry item operations
- **Order Level**: Can retry payment (max 3 attempts)
- **Payment Level**: Can retry with different payment method
- **Dispense Level**: Can trigger refund process

This comprehensive flow ensures data integrity, proper error handling, and complete audit trails for all vending machine transactions.
