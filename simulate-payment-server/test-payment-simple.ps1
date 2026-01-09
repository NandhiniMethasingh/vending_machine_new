# Simple Test Script for Payment Simulation Server
# Run this after starting the server with: mvn spring-boot:run

Write-Host "Testing Payment Simulation Server..." -ForegroundColor Green

$headers = @{"Content-Type" = "application/json"}

# Test 1: Successful Payment
Write-Host "`n=== Test 1: Successful Payment ===" -ForegroundColor Yellow
$body1 = @{
    orderId = "ORD-SUCCESS-001"
    amount = 105.00
    currency = "INR"
    paymentMethod = "credit_card"
    customerEmail = "success@test.com"
    description = "Vending Machine Purchase - Success Test"
} | ConvertTo-Json

try {
    $response1 = Invoke-RestMethod -Uri "http://localhost:8081/api/v1/payment/process" -Method POST -Headers $headers -Body $body1
    Write-Host "Payment ID: $($response1.paymentId)" -ForegroundColor Cyan
    Write-Host "Success: $($response1.success)" -ForegroundColor Cyan
    Write-Host "Message: $($response1.message)" -ForegroundColor Cyan
} catch {
    Write-Host "Error: $($_.Exception.Message)" -ForegroundColor Red
}

# Test 2: Failed Payment
Write-Host "`n=== Test 2: Failed Payment ===" -ForegroundColor Yellow
$body2 = @{
    orderId = "ORD-FAIL-002"
    amount = 250.50
    currency = "INR"
    paymentMethod = "debit_card"
    customerEmail = "fail@test.com"
    description = "Vending Machine Purchase - Fail Test"
} | ConvertTo-Json

try {
    $response2 = Invoke-RestMethod -Uri "http://localhost:8081/api/v1/payment/process" -Method POST -Headers $headers -Body $body2
    Write-Host "Payment ID: $($response2.paymentId)" -ForegroundColor Cyan
    Write-Host "Success: $($response2.success)" -ForegroundColor Cyan
    Write-Host "Message: $($response2.message)" -ForegroundColor Cyan
} catch {
    Write-Host "Error: $($_.Exception.Message)" -ForegroundColor Red
}

Write-Host "`n=== Testing Complete ===" -ForegroundColor Green
Write-Host "Note: Check the server terminal to see the payment simulation prompts and your inputs." -ForegroundColor Gray
