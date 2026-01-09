# Payment Initialization API - Database Logic Flow

## Overview
Payment initialization flows from Cart → Order → Payment → Fulfillment, utilizing existing database schema without modifications.

## Database Tables Involved

### Core Tables
- **tb_cart** - Shopping cart data
- **tb_cart_items** - Individual cart items
- **tb_orders** - Order records
- **tb_order_items** - Order line items
- **tb_payments** - Payment transactions
- **tb_fulfillment** - Order fulfillment tracking
- **tb_fulfillment_items** - Fulfillment line items
- **tb_dispense_logs** - Item dispensing records

### Supporting Tables
- **tb_vending_machines** - Machine information
- **tb_items_mtr** - Product catalog
- **tb_rate_card_mtr** - Pricing information
- **tb_vm_row_stock** - Inventory tracking
- **tb_code_list** - Status codes and lookups

## Complete Payment Flow Logic

### Phase 1: Cart to Order Conversion

**1. Fetch Cart Data**
```sql
-- Get cart with items and pricing
SELECT c.*, ci.cit_item_id, ci.cit_quantity, ci.cit_unit_price, 
       ci.cit_total_amount, i.item_name, i.item_gst_percentage
FROM tb_cart c
JOIN tb_cart_items ci ON c.crt_id = ci.cit_cart_id
JOIN tb_items_mtr i ON ci.cit_item_id = i.item_id
WHERE c.crt_session_id = ? AND c.crt_vm_mch_id = ?
  AND c.crt_status = (SELECT cl_id FROM tb_code_list WHERE cl_group = 'CART_STATUS' AND cl_value = 1)
```

**2. Validate Inventory**
```sql
-- Check stock availability for each cart item
SELECT vms.vms_quantity, vmi.vmi_row_id
FROM tb_cart_items ci
JOIN tb_vm_row_item vmi ON ci.cit_item_id = vmi.vmi_item_id 
                        AND vmi.vmi_vm_mch_id = ?
JOIN tb_vm_row_stock vms ON vmi.vmi_id = vms.vms_vmi_id
WHERE ci.cit_cart_id = ?
```

**3. Create Order Record**
```sql
INSERT INTO tb_orders (
    ord_session_id, ord_vm_mch_id, ord_cart_id, ord_paid_status,
    ord_total_quantity, ord_total_amount, ord_status, ord_created_at
) VALUES (?, ?, ?, 
    (SELECT cl_id FROM tb_code_list WHERE cl_group = 'PAYMENT_STATUS' AND cl_value = 0), -- PENDING
    ?, ?, 
    (SELECT cl_id FROM tb_code_list WHERE cl_group = 'ORDER_STATUS' AND cl_value = 1), -- CREATED
    NOW());
```

**4. Create Order Items**
```sql
INSERT INTO tb_order_items (
    oit_order_id, oit_item_id, oit_item_status, 
    oit_unit_price, oit_total_quantity, oit_total_amount
)
SELECT ?, cit_item_id, 
       (SELECT cl_id FROM tb_code_list WHERE cl_group = 'ITEM_STATUS' AND cl_value = 1), -- ACTIVE
       cit_unit_price, cit_quantity, cit_total_amount
FROM tb_cart_items 
WHERE cit_cart_id = ?;
```

**5. Update Cart Status**
```sql
UPDATE tb_cart 
SET crt_status = (SELECT cl_id FROM tb_code_list WHERE cl_group = 'CART_STATUS' AND cl_value = 2), -- CONVERTED_TO_ORDER
    crt_updated_on = NOW()
WHERE crt_id = ?;
```

### Phase 2: Payment Initialization

**1. Create Payment Record**
```sql
INSERT INTO tb_payments (
    pay_session_id, pay_vm_mch_id, pay_order_id, pay_total_amount,
    pay_status, pay_payment_mode, pay_attempt_key, pay_initiated_at
) VALUES (?, ?, ?, ?, 
    (SELECT cl_id FROM tb_code_list WHERE cl_group = 'PAYMENT_STATUS' AND cl_value = 1), -- INITIATED
    (SELECT cl_id FROM tb_code_list WHERE cl_group = 'PAYMENT_MODE' AND cl_value = ?), -- UPI/CARD etc.
    UUID(), -- Unique attempt key
    NOW());
```

**2. Call Payment Gateway**
- Send request to `http://localhost:8081/api/v1/payment/process`
- Request body includes: orderId, amount, currency, paymentMethod, customer details

**3. Update Payment with Gateway Response**
```sql
-- On Success
UPDATE tb_payments 
SET pay_status = (SELECT cl_id FROM tb_code_list WHERE cl_group = 'PAYMENT_STATUS' AND cl_value = 2), -- SUCCESS
    pay_gateway_payment_id = ?, -- From payment simulator
    pay_gateway_response = ?, -- Full response JSON
    pay_completed_at = NOW(),
    pay_last_verified_at = NOW()
WHERE pay_id = ?;

-- On Failure
UPDATE tb_payments 
SET pay_status = (SELECT cl_id FROM tb_code_list WHERE cl_group = 'PAYMENT_STATUS' AND cl_value = 3), -- FAILED
    pay_gateway_response = ?, -- Full response JSON
    pay_failure_reason = ?, -- Error message
    pay_completed_at = NOW()
WHERE pay_id = ?;
```

**4. Update Order Payment Status**
```sql
-- On Payment Success
UPDATE tb_orders 
SET ord_paid_status = (SELECT cl_id FROM tb_code_list WHERE cl_group = 'PAYMENT_STATUS' AND cl_value = 2), -- PAID
    ord_payment_reference = ?, -- Gateway payment ID
    ord_status = (SELECT cl_id FROM tb_code_list WHERE cl_group = 'ORDER_STATUS' AND cl_value = 2), -- CONFIRMED
    ord_updated_on = NOW()
WHERE ord_id = ?;

-- On Payment Failure
UPDATE tb_orders 
SET ord_paid_status = (SELECT cl_id FROM tb_code_list WHERE cl_group = 'PAYMENT_STATUS' AND cl_value = 3), -- FAILED
    ord_status = (SELECT cl_id FROM tb_code_list WHERE cl_group = 'ORDER_STATUS' AND cl_value = 5), -- CANCELLED
    ord_updated_on = NOW()
WHERE ord_id = ?;
```

### Phase 3: Order Fulfillment (Post Payment Success)

**1. Create Fulfillment Record**
```sql
INSERT INTO tb_fulfillment (
    ffl_order_id, ffl_vm_mch_id, ffl_status, ffl_initiated_at
) VALUES (?, ?, 
    (SELECT cl_id FROM tb_code_list WHERE cl_group = 'FULFILLMENT_STATUS' AND cl_value = 1), -- INITIATED
    NOW());
```

**2. Create Fulfillment Items**
```sql
INSERT INTO tb_fulfillment_items (
    ffli_ffl_id, ffli_vm_mch_id, ffli_row_id, ffli_item_id,
    ffli_quantity, ffli_requested_qty, ffli_delivered_qty
)
SELECT ?, oi.oit_order_id, vmi.vmi_row_id, oi.oit_item_id,
       oi.oit_total_quantity, oi.oit_total_quantity, 0 -- Initially 0 delivered
FROM tb_order_items oi
JOIN tb_vm_row_item vmi ON oi.oit_item_id = vmi.vmi_item_id 
                        AND vmi.vmi_vm_mch_id = ?
WHERE oi.oit_order_id = ?;
```

**3. Update Inventory**
```sql
-- Reduce stock for dispensed items
UPDATE tb_vm_row_stock vms
JOIN tb_vm_row_item vmi ON vms.vms_vmi_id = vmi.vmi_id
SET vms.vms_quantity = vms.vms_quantity - ?,
    vms.vms_last_dispense_date = NOW(),
    vms.vms_updated_on = NOW()
WHERE vmi.vmi_vm_mch_id = ? AND vmi.vmi_item_id = ?;
```

**4. Create Dispense Logs**
```sql
INSERT INTO tb_dispense_logs (
    dsp_order_id, dsp_row_id, dsp_vm_mch_id, 
    dsp_quantity, dsp_status
)
SELECT ?, vmi.vmi_row_id, vmi.vmi_vm_mch_id, 
       oi.oit_total_quantity,
       (SELECT cl_id FROM tb_code_list WHERE cl_group = 'DISPENSE_STATUS' AND cl_value = 1) -- SUCCESS
FROM tb_order_items oi
JOIN tb_vm_row_item vmi ON oi.oit_item_id = vmi.vmi_item_id 
                        AND vmi.vmi_vm_mch_id = ?
WHERE oi.oit_order_id = ?;
```

**5. Update Fulfillment Status**
```sql
UPDATE tb_fulfillment 
SET ffl_status = (SELECT cl_id FROM tb_code_list WHERE cl_group = 'FULFILLMENT_STATUS' AND cl_value = 2), -- COMPLETED
    ffl_completed_at = NOW(),
    ffl_updated_on = NOW()
WHERE ffl_id = ?;

UPDATE tb_fulfillment_items 
SET ffli_delivered_qty = ffli_requested_qty,
    ffli_updated_on = NOW()
WHERE ffli_ffl_id = ?;
```

## API Endpoint Design

### POST /api/v1/payment/initialize
**Request Body:**
```json
{
  "sessionId": "string",
  "vmMachineId": "integer",
  "paymentMode": "integer", // From tb_code_list (PAYMENT_MODE group)
  "customerInfo": {
    "email": "string (optional)",
    "phone": "string (optional)"
  }
}
```

**Response:**
```json
{
  "success": true,
  "orderId": "integer",
  "paymentId": "integer",
  "amount": "decimal",
  "status": "INITIATED|SUCCESS|FAILED",
  "message": "string",
  "gatewayPaymentId": "string (if success)",
  "failureReason": "string (if failed)"
}
```

## Status Code Groups (tb_code_list)

### CART_STATUS
- 1 = ACTIVE
- 2 = CONVERTED_TO_ORDER
- 3 = ABANDONED

### ORDER_STATUS
- 1 = CREATED
- 2 = CONFIRMED
- 3 = PROCESSING
- 4 = COMPLETED
- 5 = CANCELLED

### PAYMENT_STATUS
- 0 = PENDING
- 1 = INITIATED
- 2 = SUCCESS
- 3 = FAILED
- 4 = REFUNDED

### PAYMENT_MODE
- 1 = UPI
- 2 = CREDIT_CARD
- 3 = DEBIT_CARD
- 4 = CASH
- 5 = WALLET

### FULFILLMENT_STATUS
- 1 = INITIATED
- 2 = COMPLETED
- 3 = FAILED
- 4 = PARTIAL

### DISPENSE_STATUS
- 1 = SUCCESS
- 2 = FAILED
- 3 = PARTIAL

## Error Handling

### Validation Errors
- Cart not found or empty
- Insufficient inventory
- Invalid payment mode
- Machine not available

### Payment Errors
- Gateway timeout
- Payment declined
- Insufficient funds
- Server errors

### Fulfillment Errors
- Inventory mismatch
- Dispense mechanism failure
- Item jam

## Transaction Management

All operations within each phase should be wrapped in database transactions:
- **Phase 1**: Cart → Order conversion (atomic)
- **Phase 2**: Payment processing (atomic)
- **Phase 3**: Fulfillment (atomic with retry logic)

## Retry Logic

Failed payments can be retried:
- Update `pay_retry_count` and `pay_next_retry_at`
- Max retry limit (e.g., 3 attempts)
- Exponential backoff for retry timing
