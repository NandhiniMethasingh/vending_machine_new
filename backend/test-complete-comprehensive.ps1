# Complete Comprehensive Test for Vending Machine Backend & Payment Integration
# Author: Cascade
# Purpose: Full end-to-end test of all backend APIs and payment server integration

param(
    [string]$BackendUrl = "http://localhost:8080",
    [string]$PaymentUrl = "http://localhost:8081",
    [string]$DeviceId = "device-comprehensive-001",
    [string]$UserEmail = "comprehensive@example.com",
    [string]$UserMobile = "9876543210",
    [string]$MachineSecret = "ABC123",
    [switch]$Verbose = $false
)

# Helper function for verbose output
function Write-Verbose-Output {
    param([string]$Message)
    if ($Verbose) {
        Write-Host $Message -ForegroundColor Gray
    }
}

# Helper function for test results
function Write-Test-Result {
    param(
        [string]$TestName,
        [bool]$Success,
        [string]$Details = ""
    )
    $color = if ($Success) { "Green" } else { "Red" }
    $status = if ($Success) { "PASS" } else { "FAIL" }
    Write-Host "[$status] $TestName" -ForegroundColor $color
    if ($Details -and -not $Success) {
        Write-Host "       $Details" -ForegroundColor Yellow
    }
}

# Helper function to make HTTP requests
function Invoke-Http-Request {
    param(
        [string]$Method,
        [string]$Uri,
        [string]$Body = $null,
        [string]$ContentType = "application/json",
        [hashtable]$Headers = @{}
    )
    
    try {
        $params = @{
            Method = $Method
            Uri = $Uri
            ContentType = $ContentType
            Headers = $Headers
        }
        
        if ($Body) {
            $params.Body = $Body
        }
        
        $response = Invoke-RestMethod @params
        return @{
            Success = $true
            Response = $response
            StatusCode = 200
        }
    }
    catch {
        $statusCode = if ($_.Exception.Response) { $_.Exception.Response.StatusCode } else { 500 }
        return @{
            Success = $false
            Response = $_.Exception.Message
            StatusCode = $statusCode
        }
    }
}

# Global variables for test data
$script:SessionId = ""
$script:CartId = ""
$script:PaymentId = ""
$script:OrderId = ""
$script:IdempotencyKey = "idem-comprehensive-$(Get-Random)"

Write-Host "=== Vending Machine Complete Comprehensive Test ===" -ForegroundColor Cyan
Write-Host "Backend: $BackendUrl"
Write-Host "Payment: $PaymentUrl"
Write-Host "Device: $DeviceId"
Write-Host "User: $UserEmail"
Write-Host ""

# Test 1: Backend Health Check
Write-Host "Phase 1: Backend Server Tests" -ForegroundColor Yellow
$result = Invoke-Http-Request -Method "GET" -Uri "$BackendUrl/"
Write-Test-Result "Backend Health Check" ($result.StatusCode -eq 200 -or $result.StatusCode -eq 404) $result.Response

# Test 2: Payment Server Health Check
Write-Host "`nPhase 2: Payment Server Tests" -ForegroundColor Yellow
$result = Invoke-Http-Request -Method "GET" -Uri "$PaymentUrl/health"
Write-Test-Result "Payment Server Health Check" ($result.Success -or $result.StatusCode -eq 404) $result.Response

# Test 3: Register Temporary User
Write-Host "`nPhase 3: User Management Tests" -ForegroundColor Yellow
$userData = @{
    name = "Comprehensive Test User"
    email = $UserEmail
    mobile = $UserMobile
    deviceId = $DeviceId
} | ConvertTo-Json

$result = Invoke-Http-Request -Method "POST" -Uri "$BackendUrl/api/v1/temp-user/register" -Body $userData
if ($result.Success -and $result.Response.sessionId) {
    $script:SessionId = $result.Response.sessionId
    Write-Test-Result "Register Temporary User" $true "SessionId: $script:SessionId"
} else {
    Write-Test-Result "Register Temporary User" $false $result.Response
}

# Test 4: Validate Session
if ($script:SessionId) {
    $result = Invoke-Http-Request -Method "GET" -Uri "$BackendUrl/api/v1/temp-user/validate/$script:SessionId"
    Write-Test-Result "Validate Session" ($result.Success -and $result.Response.valid -eq $true) $result.Response
}

# Test 5: Get User by Device ID
$result = Invoke-Http-Request -Method "GET" -Uri "$BackendUrl/api/v1/temp-user/device/$DeviceId"
Write-Test-Result "Get User by Device ID" ($result.Success -and $result.Response.sessionId) $result.Response

# Test 6: Validate Invalid Session (should fail)
$result = Invoke-Http-Request -Method "GET" -Uri "$BackendUrl/api/v1/temp-user/validate/invalid-session-id"
Write-Test-Result "Validate Invalid Session (Expected Fail)" ($result.StatusCode -eq 400) $result.Response

# Test 7: Machine Public Access
Write-Host "`nPhase 4: Machine Access Tests" -ForegroundColor Yellow
$result = Invoke-Http-Request -Method "GET" -Uri "$BackendUrl/api/v1/machines/public/$MachineSecret"
Write-Test-Result "Get Public Machine Details" ($result.Success) $result.Response

# Test 8: Machine Public Access with Invalid Session
$result = Invoke-Http-Request -Method "GET" -Uri "$BackendUrl/api/v1/machines/public/$MachineSecret/with-session/invalid-session"
Write-Test-Result "Get Machine with Invalid Session (Expected Fail)" ($result.StatusCode -eq 400) $result.Response

# Test 9: Machine Public Access with Valid Session
if ($script:SessionId) {
    $result = Invoke-Http-Request -Method "GET" -Uri "$BackendUrl/api/v1/machines/public/$MachineSecret/with-session/$script:SessionId"
    Write-Test-Result "Get Machine with Valid Session" ($result.Success) $result.Response
}

# Test 10: Cart Operations
Write-Host "`nPhase 5: Cart Management Tests" -ForegroundColor Yellow
if ($script:SessionId) {
    # Add item to cart
    $cartData = @{
        sessionId = $script:SessionId
        machineId = 1
        itemId = 1
        quantity = 2
        unitPrice = 20.00
        taxRate = 0.00
    } | ConvertTo-Json
    
    $result = Invoke-Http-Request -Method "POST" -Uri "$BackendUrl/api/v1/cart/add" -Body $cartData
    if ($result.Success -and $result.Response.cartId) {
        $script:CartId = $result.Response.cartId
        Write-Test-Result "Add Item to Cart" $true "CartId: $script:CartId"
    } else {
        Write-Test-Result "Add Item to Cart" $false $result.Response
    }
    
    # Get cart by session
    $result = Invoke-Http-Request -Method "GET" -Uri "$BackendUrl/api/v1/cart/session/$script:SessionId"
    Write-Test-Result "Get Cart by Session" ($result.Success) $result.Response
    
    # Add another item to cart
    $cartData2 = @{
        sessionId = $script:SessionId
        machineId = 1
        itemId = 2
        quantity = 1
        unitPrice = 35.00
        taxRate = 12.00
    } | ConvertTo-Json
    
    $result = Invoke-Http-Request -Method "POST" -Uri "$BackendUrl/api/v1/cart/add" -Body $cartData2
    Write-Test-Result "Add Second Item to Cart" ($result.Success) $result.Response
    
    # Remove item from cart
    if ($script:CartId) {
        $result = Invoke-Http-Request -Method "DELETE" -Uri "$BackendUrl/api/v1/cart/$script:CartId/item/1"
        Write-Test-Result "Remove Item from Cart" ($result.Success) $result.Response
    }
    
    # Clear cart
    if ($script:CartId) {
        $result = Invoke-Http-Request -Method "DELETE" -Uri "$BackendUrl/api/v1/cart/$script:CartId/clear"
        Write-Test-Result "Clear Cart" ($result.Success) $result.Response
    }
}

# Test 11: Payment Integration Tests
Write-Host "`nPhase 6: Payment Integration Tests" -ForegroundColor Yellow

# Re-add items for payment testing
if ($script:SessionId) {
    $cartData = @{
        sessionId = $script:SessionId
        machineId = 1
        itemId = 1
        quantity = 2
        unitPrice = 20.00
        taxRate = 0.00
    } | ConvertTo-Json
    
    $result = Invoke-Http-Request -Method "POST" -Uri "$BackendUrl/api/v1/cart/add" -Body $cartData
    if ($result.Success -and $result.Response.cartId) {
        $script:CartId = $result.Response.cartId
        Write-Verbose-Output "Cart recreated for payment testing: $script:CartId"
    }
}

# Test 12: Initiate Payment
if ($script:SessionId -and $script:CartId) {
    $paymentData = @{
        cartId = $script:CartId
        sessionId = $script:SessionId
        paymentMethod = "UPI"
        idempotencyKey = $script:IdempotencyKey
        customerEmail = $UserEmail
        customerPhone = $UserMobile
        description = "Comprehensive test payment"
    } | ConvertTo-Json
    
    $result = Invoke-Http-Request -Method "POST" -Uri "$BackendUrl/api/v1/payment/initiate" -Body $paymentData
    if ($result.Success -and $result.Response.paymentId) {
        $script:PaymentId = $result.Response.paymentId
        $script:OrderId = $result.Response.orderId
        Write-Test-Result "Initiate Payment" $true "PaymentId: $script:PaymentId, OrderId: $script:OrderId"
    } else {
        Write-Test-Result "Initiate Payment" $false $result.Response
    }
    
    # Test 13: Idempotency Check (same key should return same payment)
    $result2 = Invoke-Http-Request -Method "POST" -Uri "$BackendUrl/api/v1/payment/initiate" -Body $paymentData
    if ($result2.Success -and $result2.Response.paymentId -eq $script:PaymentId) {
        Write-Test-Result "Idempotency Check" $true "Same paymentId returned"
    } else {
        Write-Test-Result "Idempotency Check" $false "Different paymentId or error"
    }
}

# Test 14: Payment Status Check
if ($script:PaymentId) {
    $result = Invoke-Http-Request -Method "GET" -Uri "$BackendUrl/api/v1/payment/status/$script:PaymentId"
    Write-Test-Result "Get Payment Status" ($result.Success) $result.Response
    
    # Test 15: Payment Verification
    $result = Invoke-Http-Request -Method "GET" -Uri "$BackendUrl/api/v1/payment/verify/$script:PaymentId"
    Write-Test-Result "Verify Payment" ($result.Success) $result.Response
}

# Test 16: Payment Retry
if ($script:PaymentId) {
    $result = Invoke-Http-Request -Method "POST" -Uri "$BackendUrl/api/v1/payment/retry/$script:PaymentId"
    Write-Test-Result "Retry Payment" ($result.Success -or $result.StatusCode -eq 400) $result.Response
}

# Test 17: Payment Finalize
if ($script:PaymentId) {
    $finalizeData = @{
        paymentId = $script:PaymentId
        gatewayPaymentId = ""
        gatewayResponse = "{}"
        forceComplete = $false
    } | ConvertTo-Json
    
    $result = Invoke-Http-Request -Method "POST" -Uri "$BackendUrl/api/v1/payment/finalize" -Body $finalizeData
    Write-Test-Result "Finalize Payment" ($result.Success) $result.Response
}

# Test 18: Payment Refund (expected to fail as not implemented)
if ($script:PaymentId) {
    $refundData = @{
        paymentId = $script:PaymentId
        refundAmount = 1.00
        reason = "test refund"
        partialRefund = $true
        refundReference = "refund-comprehensive-001"
    } | ConvertTo-Json
    
    $result = Invoke-Http-Request -Method "POST" -Uri "$BackendUrl/api/v1/payment/refund" -Body $refundData
    Write-Test-Result "Process Refund (Expected Fail)" ($result.StatusCode -eq 500 -or $result.StatusCode -eq 501) $result.Response
}

# Test 19: Payment Server Direct API Tests
Write-Host "`nPhase 7: Payment Server Direct Tests" -ForegroundColor Yellow

# Test payment server health
$result = Invoke-Http-Request -Method "GET" -Uri "$PaymentUrl/api/v1/payment/health"
Write-Test-Result "Payment Server API Health" ($result.Success -or $result.StatusCode -eq 404) $result.Response

# Test 20: Error Handling Tests
Write-Host "`nPhase 8: Error Handling Tests" -ForegroundColor Yellow

# Test invalid payment ID
$result = Invoke-Http-Request -Method "GET" -Uri "$BackendUrl/api/v1/payment/verify/invalid-payment-id"
Write-Test-Result "Invalid Payment ID (Expected Fail)" ($result.StatusCode -eq 404) $result.Response

# Test invalid cart operations
$result = Invoke-Http-Request -Method "DELETE" -Uri "$BackendUrl/api/v1/cart/99999/clear"
Write-Test-Result "Invalid Cart ID (Expected Fail)" ($result.StatusCode -eq 404 -or $result.StatusCode -eq 400) $result.Response

# Test 21: Database Verification Queries
Write-Host "`nPhase 9: Database Verification" -ForegroundColor Yellow
Write-Host "Run these queries in MySQL to verify data persistence:" -ForegroundColor Cyan
Write-Host ""
Write-Host "-- Check recent payments:" -ForegroundColor White
Write-Host "SELECT pay_id, pay_order_id, pay_status, pay_idempotency_key, pay_transaction_reference, pay_created_at"
Write-Host "FROM tb_payments ORDER BY pay_created_at DESC LIMIT 5;"
Write-Host ""
Write-Host "-- Check recent orders:" -ForegroundColor White
Write-Host "SELECT ord_id, ord_cart_id, ord_paid_status, ord_status, ord_payment_reference, ord_total_amount"
Write-Host "FROM tb_orders ORDER BY ord_id DESC LIMIT 5;"
Write-Host ""
Write-Host "-- Check temp users:" -ForegroundColor White
Write-Host "SELECT temp_id, temp_session_id, temp_name, temp_email, temp_device_id, temp_created_at"
Write-Host "FROM tb_temp_users ORDER BY temp_created_at DESC LIMIT 5;"
Write-Host ""

# Test Summary
Write-Host "`n=== Test Summary ===" -ForegroundColor Cyan
Write-Host "Backend URL:疏通: $BackendUrl"
Write-Host "Payment URL: $PaymentUrl"
Write-Host "Session hour: $(Get-Date -Format 'yyyy-MM-dd HH:mm:ss')"
Write-Host ""
Write-Host "Test Data Generated:" -ForegroundColor Green
Write-Host "- SessionId: $script:SessionId"
Write-Host "- CartId: $script:CartId"
Write-Host "- PaymentId: $script:PaymentId"
Write-Host "- OrderId: $script:OrderId"
Write-Host "- IdempotencyKey: $script:IdempotencyKey"
Write-Host ""
Write-Host "Next Steps:" -ForegroundColor Yellow
Write-Host "1. Check payment simulator at $PaymentUrl for payment processing"
Write-Host "2. Run database verification queries above"
Write-Host "3. Verify payment status updates in backend"
Write-Host ""
Write-Host "Complete comprehensive test finished!" -ForegroundColor Green
