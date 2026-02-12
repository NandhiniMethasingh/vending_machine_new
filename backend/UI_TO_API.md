# UI to API Mapping - Vending Machine Angular Frontend

## Table of Contents

1. [Phase 1: Machine Discovery & Product Loading](#phase-1-machine-discovery--product-loading)
2. [Phase 2: Cart Management](#phase-2-cart-management)
3. [Phase 3: Guest Authentication](#phase-3-guest-authentication)
4. [Phase 4: Order Creation](#phase-4-order-creation)
5. [Phase 5: Payment Processing](#phase-5-payment-processing)
6. [Phase 6: Hardware Integration](#phase-6-hardware-integration)

---

## Phase 1: Machine Discovery & Product Loading

### Page Load / QR Scan
**Component:** `VendingDashboardComponent` (`vending-dashboard.component.ts`)
**Event:** `ngOnInit()` - Component initialization
**Trigger:** Page load with machineId from route params

**API Called:** `GET /dashboard/machine/{machineId}`
**Service:** `VendingService.getVendingMachineItems(machineId)` (`vending.service.ts:44-46`)
**Request Payload:**
```typescript
GET /dashboard/machine/{machineId}
Path Parameters:
- machineId: number (from route params, default: 1)
```
**Data Source:** 
- `machineId` from route params (`this.route.params.subscribe()`)
- Default: `1` if not provided

**Response Payload:**
```json
{
  "success": true,
  "message": "Items retrieved successfully",
  "data": {
    "machineId": 1, (from request path parameter)
    "items": [
      {
        "itemId": 123, (from tb_vm_row_item.vmi_item_id)
        "itemName": "Coke", (from tb_items_mtr.item_name)
        "itemDescription": "Refreshing cola drink", (from tb_items_mtr.item_description)
        "itemImageUrl": "assets/coke.jpg", (from tb_items_mtr.item_image_url)
        "itemCategory": "Beverages", (from tb_items_mtr.item_category)
        "price": 25.50, (from tb_rate_card_mtr.rcm_item_price)
        "quantity": 10, (from tb_vm_row_stock.vms_quantity)
        "rowId": "A1", (from tb_vm_row_item.vmi_row_id)
        "status": 1 (from tb_vm_row_item.vmi_status)
      }
    ]
  }
}
```
**Data Source:**
- `machineId`: Echoed from request path parameter
- `items.*.itemId`: From `tb_vm_row_item.vmi_item_id`
- `items.*.itemName`: From `tb_items_mtr.item_name`
- `items.*.itemDescription`: From `tb_items_mtr.item_description`
- `items.*.itemImageUrl`: From `tb_items_mtr.item_image_url`
- `items.*.itemCategory`: From `tb_items_mtr.item_category`
- `items.*.price`: From `tb_rate_card_mtr.rcm_item_price` (current pricing)
- `items.*.quantity`: From `tb_vm_row_stock.vms_quantity`
- `items.*.rowId`: From `tb_vm_row_item.vmi_row_id`
- `items.*.status`: From `tb_vm_row_item.vmi_status`

**Response Processing:**
- Maps API response to UI format
- Adds `uiQuantity: 0` and `itemAdded: false` to each product
- Assigns colors based on item category

---

## Phase 2: Cart Management

### Add Item to Cart
**Component:** `VendingDashboardComponent`
**Event:** `(click)="addToCart(p)"` - "ADD" button click
**Trigger:** User clicks "ADD" button on product card

**API Called:** `POST /cart/items`
**Service:** `CartService.addToCart()` (`cart.service.ts:327-350`)
**Request Payload:**
```typescript
{
  sessionId: string,        // From localStorage or generated
  items: [{
    itemId: number,         // From product.productId
    quantity: number         // From item.uiQuantity or 1
  }]
}
```
**Data Source:**
- `sessionId` from `localStorage.getItem('CART_SESSION_ID')`
- `items[].itemId` from `item.product.productId`
- `items[].quantity` from `item.uiQuantity` (user input) or default 1

**Response Payload:**
```json
{
  "success": true,
  "message": "Cart updated successfully",
  "data": {
    "cartId": 12345, (from existing cart record)
    "sessionId": "SESSION_1640995200000_abc12345", (from request)
    "vmMchId": 1, (from existing cart record)
    "totalPieces": 5, (calculated from cart items)
    "totalAmount": 127.50, (calculated from cart items)
    "status": 1, (from existing cart record)
    "items": [
      {
        "cartItemId": 678, (from tb_cart_items.cit_id)
        "itemId": 123, (from tb_cart_items.cit_item_id)
        "itemName": "Coke", (from tb_items_mtr.item_name)
        "quantity": 3, (from tb_cart_items.cit_quantity)
        "unitPrice": 25.50, (from tb_cart_items.cit_unit_price)
        "totalAmount": 76.50, (calculated: quantity * unitPrice)
        "status": 1 (from tb_cart_items.cit_status)
      }
    ]
  }
}
```
**Data Source:**
- `cartId`: From existing `tb_cart.crt_id`
- `sessionId`: From request
- `vmMchId`: From existing `tb_cart.crt_vm_mch_id`
- `totalPieces`: Calculated from sum of `tb_cart_items.cit_quantity`
- `totalAmount`: Calculated from sum of `tb_cart_items.cit_total_amount`
- `status`: From existing `tb_cart.crt_status`
- `items[].cartItemId`: From `tb_cart_items.cit_id`
- `items[].itemId`: From `tb_cart_items.cit_item_id`
- `items[].itemName`: From `tb_items_mtr.item_name`
- `items[].quantity`: From `tb_cart_items.cit_quantity`
- `items[].unitPrice`: From `tb_cart_items.cit_unit_price`
- `items[].totalAmount`: From `tb_cart_items.cit_total_amount`
- `items[].status`: From `tb_cart_items.cit_status`

**Side Effects:**
- Updates local `cartItems` array
- Emits `items$.next()` for UI updates
- Shows "Item added to cart" feedback for 2 seconds

### Increase Quantity
**Component:** `VendingDashboardComponent`
**Event:** `(click)="increaseQty(p)"` - "+" button click
**Trigger:** User clicks "+" button on product quantity selector

**API Called:** `POST /cart/items/update`
**Service:** `CartService.updateQuantity()` (`cart.service.ts:354-375`)
**Request Payload:**
```typescript
{
  sessionId: string,
  items: [{
    itemId: number,         // From product.productId
    quantity: number         // Delta change (+1)
  }]
}
```
**Data Source:**
- `sessionId` from `localStorage.getItem('CART_SESSION_ID')`
- `items[].itemId` from `item.product.productId`
- `items[].quantity` as delta (`+1`)

**Response Payload:** Same as Add Item to Cart (updated cart state)

### Decrease Quantity
**Component:** `VendingDashboardComponent`
**Event:** `(click)="decreaseQty(p)"` - "-" button click
**Trigger:** User clicks "-" button on product quantity selector

**API Called:** `POST /cart/items/update`
**Service:** `CartService.updateQuantity()` with `-1` delta
**Request Payload:**
```typescript
{
  sessionId: string,
  items: [{
    itemId: number,         // From product.productId
    quantity: number         // Delta change (-1)
  }]
}
```
**Data Source:**
- `sessionId` from `localStorage.getItem('CART_SESSION_ID')`
- `items[].itemId` from `item.product.productId`
- `items[].quantity` as delta (`-1`)

**Response Payload:** Same as Add Item to Cart (updated cart state)

### Direct Quantity Input
**Component:** `VendingDashboardComponent`
**Event:** `(ngModelChange)="onQtyInput(p)"` - Input field change
**Trigger:** User types quantity directly in input field

**API Called:** None (UI-only validation)
**Service:** Updates local state only
**Validation:** 
- Min: 0, Max: `item.stock`
- Calls `calculateDashboardTotal()` for live total update

### View Cart
**Component:** `CartComponent` (`cart.component.ts`)
**Event:** `ngOnInit()` - Page load
**Trigger:** Navigation to `/cart` route

**API Called:** `GET /cart?sessionId={sessionId}&vmMchId={machineId}`
**Service:** `CartService.loadExistingCart()` (`cart.service.ts:267-297`)
**Request Payload:**
```typescript
GET /cart?sessionId=SESSION_1640995200000_abc12345&vmMchId=1
Query Parameters:
- sessionId: string (from localStorage)
- vmMchId: number (optional, from cart service)
```
**Data Source:**
- `sessionId` from `localStorage.getItem('CART_SESSION_ID')`
- `vmMchId` optional, from frontend cart service machine context

**Response Payload:**
```json
{
  "success": true,
  "message": "Cart retrieved successfully",
  "data": {
    "cartId": 12345, (from tb_cart.crt_id)
    "sessionId": "SESSION_1640995200000_abc12345", (from tb_cart.crt_session_id)
    "vmMchId": 1, (from tb_cart.crt_vm_mch_id)
    "totalPieces": 5, (from tb_cart.crt_total_pieces)
    "totalAmount": 127.50, (from tb_cart.crt_total_amount)
    "status": 1, (from tb_cart.crt_status)
    "items": [
      {
        "cartItemId": 678, (from tb_cart_items.cit_id)
        "itemId": 123, (from tb_cart_items.cit_item_id)
        "itemName": "Coke", (from tb_items_mtr.item_name)
        "itemDescription": "Refreshing cola drink", (from tb_items_mtr.item_description)
        "itemImageUrl": "assets/coke.jpg", (from tb_items_mtr.item_image_url)
        "quantity": 3, (from tb_cart_items.cit_quantity)
        "unitPrice": 25.50, (from tb_cart_items.cit_unit_price)
        "totalAmount": 76.50, (from tb_cart_items.cit_total_amount)
        "status": 1 (from tb_cart_items.cit_status)
      }
    ]
  }
}
```
**Data Source:**
- `cartId`: From `tb_cart.crt_id`
- `sessionId`: From `tb_cart.crt_session_id`
- `vmMchId`: From `tb_cart.crt_vm_mch_id`
- `totalPieces`: From `tb_cart.crt_total_pieces`
- `totalAmount`: From `tb_cart.crt_total_amount`
- `status`: From `tb_cart.crt_status`
- `items[].cartItemId`: From `tb_cart_items.cit_id`
- `items[].itemId`: From `tb_cart_items.cit_item_id`
- `items[].itemName`: From `tb_items_mtr.item_name`
- `items[].itemDescription`: From `tb_items_mtr.item_description`
- `items[].itemImageUrl`: From `tb_items_mtr.item_image_url`
- `items[].quantity`: From `tb_cart_items.cit_quantity`
- `items[].unitPrice`: From `tb_cart_items.cit_unit_price`
- `items[].totalAmount`: From `tb_cart_items.cit_total_amount`
- `items[].status`: From `tb_cart_items.cit_status`

### Cart Quantity Updates (Cart Page)
**Component:** `CartComponent`
**Events:** 
- `(click)="increase(slotId)"` - "+" button
- `(click)="decrease(slotId)"` - "-" button
- `(input)="onQuantityInput(slotId, $event)" - Direct input

**API Called:** `POST /cart/items/update`
**Service:** `CartService.updateQuantity()` (`cart.service.ts:354-375`)
**Payload:** Delta quantity changes only

### Create Cart (Auto)
**Component:** `CartService` (internal)
**Event:** `createCartIfNeeded()` - Called when adding first item
**Trigger:** First cart operation without existing cart

**API Called:** `POST /cart/create`
**Service:** `CartService.createCartIfNeeded()` (`cart.service.ts:301-323`)
**Request Payload:**
```typescript
{
  machineId: number         // From CartService.machineId
}
```
**Data Source:** `machineId` set when dashboard loads

**Response Payload:**
```json
{
  "success": true,
  "message": "Cart created successfully",
  "data": {
    "cartId": 12345, (auto-generated by database sequence)
    "sessionId": "SESSION_1640995200000_abc12345", (from request or generated)
    "vmMchId": 1, (from request.machineId)
    "totalPieces": 0, (calculated - empty cart)
    "totalAmount": 0.00, (calculated - empty cart)
    "status": 1, (hardcoded - ACTIVE)
    "items": [], (empty - new cart)
    "createdAt": "2024-01-01T10:00:00", (auto-generated by system)
    "updatedOn": "2024-01-01T10:00:00", (auto-generated by system)
    "message": "Cart created successfully with session ID: SESSION_1640995200000_abc12345" (service-generated)
  }
}
```
**Data Source:**
- `cartId`: Auto-generated by database sequence `tb_cart.crt_id`
- `sessionId`: From request or generated by `generateUniqueSessionId()`
- `vmMchId`: From request.machineId
- `totalPieces`: Calculated (0 for new cart)
- `totalAmount`: Calculated (0 for new cart)
- `status`: Hardcoded (1 = ACTIVE)
- `items`: Empty array for new cart
- `createdAt`: Auto-generated by `LocalDateTime.now()`
- `updatedOn`: Auto-generated by `LocalDateTime.now()`
- `message`: Service-generated with session ID

---

## Phase 3: Guest Authentication

### Create Guest Account
**Component:** `CartComponent`
**Event:** `(click)="createAccount()"` - "Create Account" button
**Trigger:** User checks "Create User" checkbox and fills form

**API Called:** `POST /guest/customer`
**Service:** `CartService.registerGuestCustomer()` (`cart.service.ts:427-437`)
**Request Payload:**
```typescript
{
  name: string,           // From customerName input
  email: string,          // From customerEmail input
  phone: string,          // From customerPhone input
  password: string,        // From customerPassword input
  sessionId: string        // From localStorage
}
```
**Data Source:**
- Form fields: `customerName`, `customerEmail`, `customerPhone`, `customerPassword`
- `sessionId` from `localStorage.getItem('CART_SESSION_ID')`

**Response Payload:**
```json
{
  "success": true,
  "message": "Customer registered successfully",
  "data": {
    "customerId": 12345, (auto-generated by database sequence)
    "personId": 67890, (auto-generated by database sequence)
    "name": "John Doe", (from request.name)
    "email": "john@example.com", (from request.email)
    "phone": "9876543210", (from request.phone)
    "status": 1, (hardcoded - ACTIVE)
    "createdAt": "2024-01-01T10:00:00", (auto-generated by system)
    "sessionId": "SESSION_1640995200000_abc12345" (from request.sessionId)
  }
}
```
**Data Source:**
- `customerId`: Auto-generated by database sequence `tb_customer_mtr.cus_id`
- `personId`: Auto-generated by database sequence `tb_person_mtr.person_id`
- `name`: From request.name
- `email`: From request.email
- `phone`: From request.phone
- `status`: Hardcoded (1 = ACTIVE)
- `createdAt`: Auto-generated by `LocalDateTime.now()`
- `sessionId`: From request.sessionId

**Validation:**
- Phone: `/^[0-9]{10}$/` (10 digits)
- Email: `/^[^\s@]+@[^\s@]+\.[^\s@]+$/` (email format)
- Required fields: name, phone, email, password

---

## Phase 4: Order Creation

### Proceed to Payment
**Component:** `CartComponent`
**Event:** `(click)="proceedToPay()"` - "PROCEED TO PAY" button
**Trigger:** User clicks payment button after reviewing cart

**API Called:** `POST /orders/create`
**Service:** `OrderService.createOrder()` (`order.service.ts:14-19`)
**Request Payload:**
```typescript
{
  sessionId: string,           // From localStorage
  vmMchId: number,           // From cart snapshot
  cartId: number,             // From cart snapshot
  paidStatus: 1,              // Mock success
  status: 1,                  // Created
  paymentReference: string,     // Generated: 'PAY_' + Date.now()
  totalQuantity: number,        // Sum of all item quantities
  totalAmount: number,          // Sum of all item totals
  items: [{
    itemId: number,           // From product.productId
    itemStatus: 1,           // Active
    unitPrice: number,         // From product.price
    totalQuantity: number,     // From item.quantity
    totalAmount: number        // price * quantity
  }]
}
```
**Data Source:**
- Cart snapshot from `CartService.getCartSnapshot()`
- Calculated totals from cart items
- Generated payment reference with timestamp

**Response Payload:**
```json
{
  "success": true,
  "message": "Order created successfully",
  "data": {
    "orderId": 67890, (auto-generated by database sequence)
    "sessionId": "SESSION_1640995200000_abc12345", (from request)
    "vmMchId": 1, (from request.vmMchId)
    "cartId": 12345, (from request.cartId)
    "paidStatus": 1, (from request.paidStatus)
    "status": 1, (from request.status)
    "paymentReference": "PAY_1640995200000_abc12345", (from request)
    "totalQuantity": 5, (from request.totalQuantity)
    "totalAmount": 127.50, (from request.totalAmount)
    "createdAt": "2024-01-01T10:00:00", (auto-generated by system)
    "updatedOn": "2024-01-01T10:00:00", (auto-generated by system)
    "items": [
      {
        "orderItemId": 11111, (auto-generated by database sequence)
        "itemId": 123, (from request.items[].itemId)
        "itemStatus": 1, (from request.items[].itemStatus)
        "unitPrice": 25.50, (from request.items[].unitPrice)
        "totalQuantity": 3, (from request.items[].totalQuantity)
        "totalAmount": 76.50, (from request.items[].totalAmount)
      }
    ]
  }
}
```
**Data Source:**
- `orderId`: Auto-generated by database sequence `tb_orders.ord_id`
- `sessionId`: From request.sessionId
- `vmMchId`: From request.vmMchId
- `cartId`: From request.cartId
- `paidStatus`: From request.paidStatus
- `status`: From request.status
- `paymentReference`: From request.paymentReference
- `totalQuantity`: From request.totalQuantity
- `totalAmount`: From request.totalAmount
- `createdAt`: Auto-generated by `LocalDateTime.now()`
- `updatedOn`: Auto-generated by `LocalDateTime.now()`
- `items[].orderItemId`: Auto-generated by database sequence `tb_order_items.oit_id`
- `items[].itemId`: From request.items[].itemId
- `items[].itemStatus`: From request.items[].itemStatus
- `items[].unitPrice`: From request.items[].unitPrice
- `items[].totalQuantity`: From request.items[].totalQuantity
- `items[].totalAmount`: From request.items[].totalAmount

**Flow:**
1. Navigate to `/loading` page
2. Create order via API
3. On success: Navigate to `/payment-success` after 2 seconds
4. On error: Show alert and return to cart

---

## Phase 5: Payment Processing

### Initiate Payment
**Component:** Not directly implemented (mock flow)
**Event:** Order creation success
**Trigger:** Automatic after order creation

**API Called:** `POST /payment/initiate` (planned)
**Service:** `PaymentService.initiatePayment()` (`payment.service.ts:22-31`)
**Request Payload:**
```typescript
{
  sessionId: string,    // From localStorage
  amount: number        // Order total amount
}
```
**Data Source:**
- `sessionId` from `localStorage.getItem('CART_SESSION_ID')`
- `amount` passed as parameter (from order total)

**Response Payload:**
```json
{
  "success": true,
  "message": "Payment initiated successfully",
  "data": {
    "paymentId": "PAY_1640995200000_xyz789", (generated by payment gateway)
    "sessionId": "SESSION_1640995200000_abc12345", (from request)
    "amount": 127.50, (from request.amount)
    "status": "PENDING", (hardcoded - PENDING)
    "paymentUrl": "https://payment-gateway.com/pay/xyz789", (generated by gateway)
    "expiresAt": "2024-01-01T10:15:00", (calculated - 15 minutes)
    "createdAt": "2024-01-01T10:00:00", (auto-generated by system)
  }
}
```
**Data Source:**
- `paymentId`: Generated by payment gateway integration
- `sessionId`: From request.sessionId
- `amount`: From request.amount
- `status`: Hardcoded (PENDING)
- `paymentUrl`: Generated by payment gateway
- `expiresAt`: Calculated as `createdAt + 15 minutes`
- `createdAt`: Auto-generated by `LocalDateTime.now()`

### Confirm Payment
**Component:** Not implemented
**Event:** Payment gateway callback
**Trigger:** Payment completion

**API Called:** `POST /payment/confirm`
**Service:** `PaymentService.confirmPayment()` (`payment.service.ts:36-41`)
**Request Payload:**
```typescript
{
  paymentId: string,    // Payment gateway ID
  status: 'SUCCESS'     // Confirmation status
}
```
**Data Source:**
- `paymentId`: From payment gateway callback
- `status`: From payment gateway callback

**Response Payload:**
```json
{
  "success": true,
  "message": "Payment confirmed successfully",
  "data": {
    "paymentId": "PAY_1640995200000_xyz789", (from request.paymentId)
    "status": "SUCCESS", (from request.status)
    "confirmedAt": "2024-01-01T10:05:00", (auto-generated by system)
    "orderId": 67890, (from payment record lookup)
    "amount": 127.50, (from payment record)
  }
}
```
**Data Source:**
- `paymentId`: From request.paymentId
- `status`: From request.status
- `confirmedAt`: Auto-generated by `LocalDateTime.now()`
- `orderId`: From payment record lookup
- `amount`: From payment record

---

## Phase 6: Hardware Integration

### Send Vend Command
**Component:** Not directly exposed (service method)
**Event:** Order completion / payment success
**Trigger:** Automatic after successful payment

**API Called:** `POST /api/v1/vend` (Hardware endpoint)
**Service:** `VendingService.sendVendCommand()` (`vending.service.ts:76-81`)
**Request Payload:**
```typescript
{
  slot_id: number,      // Product slot identifier
  quantity: number      // Quantity to dispense
}[]
```
**Data Source:**
- From order items
- Maps `productId` to `slot_id`

**Response Payload:**
```json
{
  "success": true,
  "message": "Vend command sent successfully",
  "data": {
    "commandId": "CMD_1640995200000_123", (generated by hardware service)
    "status": "SENT", (hardcoded - SENT)
    "items": [
      {
        "slot_id": "A1", (from request)
        "quantity": 2, (from request)
        "status": "PENDING", (hardcoded - PENDING)
        "dispensedAt": null (not yet dispensed)
      }
    ],
    "sentAt": "2024-01-01T10:00:00", (auto-generated by system)
  }
}
```
**Data Source:**
- `commandId`: Generated by hardware service
- `status`: Hardcoded (SENT)
- `items[].slot_id`: From request
- `items[].quantity`: From request
- `items[].status`: Hardcoded (PENDING)
- `items[].dispensedAt`: Null initially
- `sentAt`: Auto-generated by `LocalDateTime.now()`

**Hardware Endpoint:** `http://localhost:8080/api/v1/vend`
**Alternative:** `http://172.16.109.147:8080/dispense` (configured)

---

## Component to API Summary

| Component | Action/Event | Button/Element | API Called | Service Method | Payload Source |
|-----------|---------------|----------------|--------------|----------------|----------------|
| **VendingDashboardComponent** | Page Load | Route initialization | `GET /dashboard/machine/{machineId}` | `VendingService.getVendingMachineItems()` | Route params (`machineId`) |
| **VendingDashboardComponent** | Add to Cart | "ADD" button | `POST /cart/items` | `CartService.addToCart()` | `item.productId`, `item.uiQuantity` |
| **VendingDashboardComponent** | Increase Qty | "+" button | `POST /cart/items/update` | `CartService.updateQuantity()` | `item.productId`, delta `+1` |
| **VendingDashboardComponent** | Decrease Qty | "-" button | `POST /cart/items/update` | `CartService.updateQuantity()` | `item.productId`, delta `-1` |
| **VendingDashboardComponent** | Qty Input | Input field | None (UI only) | Local state update | Direct input value |
| **VendingDashboardComponent** | Buy Now | "Buy Now" button | `POST /cart/items` + Navigation | `CartService.addToCart()` + Router | Same as Add + nav to cart |
| **CartComponent** | Page Load | Route `/cart` | `GET /cart` | `CartService.loadExistingCart()` | `sessionId`, `machineId` |
| **CartComponent** | Increase Qty | "+" button | `POST /cart/items/update` | `CartService.updateQuantity()` | `slotId`, delta `+1` |
| **CartComponent** | Decrease Qty | "-" button | `POST /cart/items/update` | `CartService.updateQuantity()` | `slotId`, delta `-1` |
| **CartComponent** | Qty Input | Input field | `POST /cart/items/update` | `CartService.updateQuantity()` | `slotId`, calculated delta |
| **CartComponent** | Create Account | "Create Account" button | `POST /guest/customer` | `CartService.registerGuestCustomer()` | Form fields + `sessionId` |
| **CartComponent** | Proceed to Pay | "PROCEED TO PAY" button | `POST /orders/create` | `OrderService.createOrder()` | Cart snapshot + calculated totals |
| **OrderService** | Create Order | Internal call | `POST /orders/create` | `OrderService.createOrder()` | Passed payload |
| **PaymentService** | Initiate Payment | Order success | `POST /payment/initiate` | `PaymentService.initiatePayment()` | `sessionId`, `amount` |
| **PaymentService** | Confirm Payment | Gateway callback | `POST /payment/confirm` | `PaymentService.confirmPayment()` | `paymentId`, status |
| **VendingService** | Vend Command | Order completion | `POST /api/v1/vend` | `VendingService.sendVendCommand()` | Order items mapped to slots |

---

## Data Flow Architecture

### Session Management
1. **Session ID Generation:** Created on first cart operation
2. **Storage:** `localStorage.getItem('CART_SESSION_ID')`
3. **Persistence:** Maintained across page refreshes
4. **Invalidation:** Cleared on cart clear or session expiry

### State Management
1. **Local State:** Component-level `items[]` arrays
2. **Service State:** `BehaviorSubject<SelectedItem[]>` for reactive updates
3. **API Sync:** Changes immediately sent to backend
4. **UI Updates:** `items$.next()` triggers change detection

### Error Handling
1. **Network Errors:** Console logging + user alerts
2. **Validation Errors:** Form field highlighting
3. **Empty Cart:** Alert messages and navigation guards
4. **Payment Failures:** Return to cart with error message

### Navigation Flow
```
Dashboard → Cart → Loading → Payment Success
    ↓         ↓         ↓              ↓
Load      Add/     Create        Hardware
Products   Update    Order          Vend
```

---

## API Endpoint Mappings

| Frontend Service | Backend API | HTTP Method | Purpose |
|-----------------|--------------|--------------|---------|
| `VendingService.getVendingMachineItems()` | `/dashboard/machine/{machineId}` | GET | Load product catalog |
| `CartService.createCartIfNeeded()` | `/cart/create` | POST | Create new cart |
| `CartService.addToCart()` | `/cart/items` | POST | Add items to cart |
| `CartService.updateQuantity()` | `/cart/items/update` | POST | Update item quantities |
| `CartService.loadExistingCart()` | `/cart` | GET | Load existing cart |
| `CartService.registerGuestCustomer()` | `/guest/customer` | POST | Create guest account |
| `OrderService.createOrder()` | `/orders/create` | POST | Convert cart to order |
| `PaymentService.initiatePayment()` | `/payment/initiate` | POST | Start payment process |
| `PaymentService.confirmPayment()` | `/payment/confirm` | POST | Confirm payment |
| `VendingService.sendVendCommand()` | `/api/v1/vend` | POST | Dispense products |

---

## Payload Data Sources

### User Input Sources
- **Form Fields:** Direct user input (name, email, phone, password)
- **Product Selection:** Click events on product cards
- **Quantity Controls:** Button clicks and input field changes
- **Navigation:** Route parameters and browser storage

### Computed Data Sources
- **Cart Totals:** Calculated from `items.reduce()`
- **Payment References:** Generated with `Date.now()`
- **Session IDs:** `crypto.randomUUID()` or localStorage
- **Delta Quantities:** Difference between old and new values

### Storage Sources
- **localStorage:** `CART_SESSION_ID`, `sessionId`
- **Component State:** `items[]`, `totalAmount`, `uiQuantity`
- **Service State:** `BehaviorSubject` streams for reactive updates
- **Route Params:** `machineId` from URL path
