# Test Script for New Session ID Generation API
# Tests the modified cart creation that generates session IDs

$BaseUrl = "http://localhost:8080/api/v1"

Write-Host "Testing New Session ID Generation API" -ForegroundColor Cyan
Write-Host "======================================" -ForegroundColor Cyan
Write-Host ""

# Test 1: Create cart without session ID (should generate one)
Write-Host "Test 1: Creating cart without session ID (backend should generate)" -ForegroundColor Yellow
try {
    $body = @{
        machineId = 1
        userId = $null
    } | ConvertTo-Json
    
    $response = Invoke-RestMethod -Uri "$BaseUrl/cart/create" -Method Post -Body $body -ContentType "application/json"
    
    if ($response.success -and $response.data.sessionId) {
        Write-Host "✅ SUCCESS: Generated session ID: $($response.data.sessionId)" -ForegroundColor Green
        Write-Host "   Cart ID: $($response.data.cartId)" -ForegroundColor White
        Write-Host "   Message: $($response.data.message)" -ForegroundColor Gray
        $generatedSessionId = $response.data.sessionId
    } else {
        Write-Host "❌ FAILED: No session ID generated" -ForegroundColor Red
        exit 1
    }
} catch {
    Write-Host "❌ FAILED: $($_.Exception.Message)" -ForegroundColor Red
    exit 1
}

Write-Host ""

# Test 2: Retrieve cart using generated session ID
Write-Host "Test 2: Retrieving cart with generated session ID" -ForegroundColor Yellow
try {
    $response = Invoke-RestMethod -Uri "$BaseUrl/cart?sessionId=$generatedSessionId" -Method Get
    
    if ($response.success -and $response.data.cartId) {
        Write-Host "✅ SUCCESS: Cart retrieved successfully" -ForegroundColor Green
        Write-Host "   Session ID: $($response.data.sessionId)" -ForegroundColor White
        Write-Host "   Cart ID: $($response.data.cartId)" -ForegroundColor White
    } else {
        Write-Host "❌ FAILED: Could not retrieve cart" -ForegroundColor Red
    }
} catch {
    Write-Host "❌ FAILED: $($_.Exception.Message)" -ForegroundColor Red
}

Write-Host ""

# Test 3: Create cart with custom session ID (should still work)
Write-Host "Test 3: Creating cart with custom session ID" -ForegroundColor Yellow
try {
    $body = @{
        machineId = 1
        sessionId = "CUSTOM_TEST_SESSION_$(Get-Random -Maximum 9999)"
        userId = $null
    } | ConvertTo-Json
    
    $response = Invoke-RestMethod -Uri "$BaseUrl/cart/create" -Method Post -Body $body -ContentType "application/json"
    
    if ($response.success -and $response.data.sessionId -like "CUSTOM_TEST_SESSION*") {
        Write-Host "✅ SUCCESS: Custom session ID accepted" -ForegroundColor Green
        Write-Host "   Session ID: $($response.data.sessionId)" -ForegroundColor White
        Write-Host "   Cart ID: $($response.data.cartId)" -ForegroundColor White
    } else {
        Write-Host "❌ FAILED: Custom session ID not handled properly" -ForegroundColor Red
    }
} catch {
    Write-Host "❌ FAILED: $($_.Exception.Message)" -ForegroundColor Red
}

Write-Host ""
Write-Host "======================================" -ForegroundColor Cyan
Write-Host "Session ID Generation Test Complete!" -ForegroundColor Green
Write-Host "======================================" -ForegroundColor Cyan
