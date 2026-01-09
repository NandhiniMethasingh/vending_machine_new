# Payment Simulation Server

A simple Spring Boot server that simulates payment gateway functionality for testing the vending machine application.

## Quick Start

1. **Start the server:**
```bash
cd simulate-payment-server
mvn spring-boot:run
```

2. **Server runs on port 8081**

3. **Test with a payment request:**
```powershell
$headers = @{"Content-Type" = "application/json"}
$body = @{
    orderId = "ORD12345"
    amount = 105.00
    currency = "INR"
    paymentMethod = "credit_card"
    customerEmail = "test@example.com"
    description = "Vending Machine Purchase"
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:8081/api/v1/payment/process" -Method POST -Headers $headers -Body $body
```

4. **When prompted in terminal, input payment outcome:**
   - `y` - Accept payment (SUCCESS)
   - `n` - Reject payment (FAILED)
   - `t` - Timeout error
   - `i` - Insufficient funds
   - `c` - Card declined
   - `s` - Server error

## Features

- **Interactive Payment Processing**: When a payment request is received, the server prompts in the terminal for payment outcome
- **Multiple Payment Scenarios**: Simulate success, failure, and various error conditions
- **RESTful API**: Compatible with standard payment gateway APIs
- **Real-time Terminal Interaction**: See payment details and choose outcomes in real-time

## API Endpoints

### Process Payment
```
POST /api/v1/payment/process
```

**Request Body:**
```json
{
  "orderId": "string",
  "amount": "decimal",
  "currency": "string",
  "paymentMethod": "string",
  "customerEmail": "string (optional)",
  "customerPhone": "string (optional)",
  "description": "string (optional)"
}
```

**Response:**
```json
{
  "paymentId": "string",
  "orderId": "string",
  "success": "boolean",
  "message": "string",
  "status": "string",
  "processedAt": "datetime",
  "transactionId": "string",
  "gatewayResponse": "string"
}
```

### Get Payment Status
```
GET /api/v1/payment/status/{paymentId}
```

## Payment Simulation Options

When a payment request is processed, the terminal will show:

```
=== PAYMENT SIMULATION ===
Order ID: ORD12345
Amount: 105.00 INR
Payment Method: credit_card
Customer Email: test@example.com

Payment Options:
y - Accept payment (SUCCESS)
n - Reject payment (FAILED)
t - Timeout error
i - Insufficient funds
c - Card declined
s - Server error
Choose payment outcome:
```

### Options Explained:

- **y** - Payment succeeds (SUCCESS)
- **n** - Payment rejected by user (FAILED)
- **t** - Payment gateway timeout
- **i** - Insufficient funds error
- **c** - Card declined by bank
- **s** - Server error from gateway

## Testing with PowerShell

```powershell
$headers = @{"Content-Type" = "application/json"}
$body = @{
    orderId = "ORD12345"
    amount = 105.00
    currency = "INR"
    paymentMethod = "credit_card"
    customerEmail = "test@example.com"
    description = "Vending Machine Purchase"
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:8081/api/v1/payment/process" -Method POST -Headers $headers -Body $body
```

## Integration with Vending Machine

The vending machine backend can integrate with this payment simulator by:

1. Sending payment requests to `http://localhost:8081/api/v1/payment/process`
2. Handling the response to update order status
3. Using the payment ID for tracking and status checks

## Error Scenarios

The simulator can help test:
- Network timeouts
- Payment failures
- Insufficient funds
- Card declines
- Server errors
- Invalid payment requests

## Benefits

- No real payment gateway required for testing
- Interactive testing environment
- Multiple error scenarios
- Real-time feedback
- Easy to integrate with existing codebase
