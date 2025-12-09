# Simple Vending Machine API Test Script

# Base URL
$BASE_URL = "http://localhost:3000/v1"

Write-Host "=== Vending Machine API Test ===" -ForegroundColor Green

# Test 1: Health Check
Write-Host "`n1. Testing Intermediate Server Health..." -ForegroundColor Yellow
try {
    $response = Invoke-RestMethod -Uri "http://localhost:3000/health" -Method GET -ErrorAction Stop
    Write-Host "[SUCCESS] Intermediate Server is healthy" -ForegroundColor Green
    $response | ConvertTo-Json -Depth 3 | Out-Host
} catch {
    Write-Host "[ERROR] Intermediate Server health check failed: $_" -ForegroundColor Red
}

# Test 2: Machine Inventory (QR Code Access)
Write-Host "`n2. Testing Machine Inventory Access..." -ForegroundColor Yellow
$machineSecret = "test-machine-secret-123"
try {
    $response = Invoke-RestMethod -Uri "$BASE_URL/machines/$machineSecret/inventory" -Method GET -ErrorAction Stop
    Write-Host "[SUCCESS] Machine inventory retrieved successfully" -ForegroundColor Green
    $response | ConvertTo-Json -Depth 3 | Out-Host
} catch {
    Write-Host "[ERROR] Machine inventory test failed: $_" -ForegroundColor Red
}

# Test 3: User Registration
Write-Host "`n3. Testing User Registration..." -ForegroundColor Yellow
$registerBody = @{
    name = "Test User"
    email = "test@example.com"
    password = "password123"
    mobile = "1234567890"
} | ConvertTo-Json -Compress

try {
    $response = Invoke-RestMethod -Uri "$BASE_URL/auth/register" -Method POST -Body $registerBody -ContentType "application/json" -ErrorAction Stop
    $script:token = $response.token
    Write-Host "[SUCCESS] User registered successfully" -ForegroundColor Green
    Write-Host "Token: $($script:token)" -ForegroundColor Cyan
} catch {
    Write-Host "[WARNING] Registration test failed, trying login instead: $_" -ForegroundColor Yellow
    
    # Try to login
    $loginBody = @{
        email = "test@example.com"
        password = "password123"
    } | ConvertTo-Json -Compress

    try {
        $response = Invoke-RestMethod -Uri "$BASE_URL/auth/login" -Method POST -Body $loginBody -ContentType "application/json" -ErrorAction Stop
        $script:token = $response.token
        Write-Host "[SUCCESS] User login successful" -ForegroundColor Green
        Write-Host "Token: $($script:token)" -ForegroundColor Cyan
    } catch {
        Write-Host "[ERROR] Login also failed: $_" -ForegroundColor Red
    }
}

# Only continue if we have a token
if ($script:token) {
    $headers = @{
        "Authorization" = "Bearer $($script:token)"
    }

    # Test 4: Get Cart
    Write-Host "`n4. Testing Get Cart..." -ForegroundColor Yellow
    try {
        $response = Invoke-RestMethod -Uri "$BASE_URL/cart?machineSecret=$machineSecret" -Method GET -Headers $headers -ErrorAction Stop
        Write-Host "[SUCCESS] Cart retrieved successfully" -ForegroundColor Green
        $response | ConvertTo-Json -Depth 3 | Out-Host
    } catch {
        Write-Host "[ERROR] Get cart test failed: $_" -ForegroundColor Red
    }

    # Test 5: Add to Cart
    Write-Host "`n5. Testing Add to Cart..." -ForegroundColor Yellow
    $addToCartBody = @{
        productId = "550e8400-e29b-41d4-a716-446655440000"  # Sample UUID
        quantity = 1
    } | ConvertTo-Json -Compress

    try {
        $response = Invoke-RestMethod -Uri "$BASE_URL/cart/add?machineSecret=$machineSecret" -Method POST -Body $addToCartBody -Headers $headers -ContentType "application/json" -ErrorAction Stop
        Write-Host "[SUCCESS] Item added to cart successfully" -ForegroundColor Green
        $response | ConvertTo-Json -Depth 3 | Out-Host
    } catch {
        Write-Host "[ERROR] Add to cart test failed: $_" -ForegroundColor Red
    }
}

Write-Host "`n=== Test Complete ===" -ForegroundColor Green
