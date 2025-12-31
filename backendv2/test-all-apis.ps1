# Test All API Endpoints and Update Documentation

Write-Host "=== Testing All API Endpoints ===`n"

$baseUri = "http://localhost:8080"
$testResults = @()

# Test 1: Register Temporary User
Write-Host "Testing 1️⃣ Register Temporary User..."
try {
    $body = @{
        name = "Test User"
        email = "test@mail.com"
        machineSerial = "VM-CHN-001"
    } | ConvertTo-Json
    
    $response = Invoke-RestMethod -Method POST -Uri "$baseUri/api/v1/temp-user/register" -ContentType "application/json" -Body $body
    $sessionId = $response.sessionId
    $machineId = $response.machineId
    
    Write-Host "✅ Status: WORKING"
    Write-Host "   Session: $sessionId"
    Write-Host "   Machine ID: $machineId"
    $testResults += "1️⃣ Register Temporary User: ✅ WORKING"
} catch {
    Write-Host "❌ Status: NOT WORKING"
    Write-Host "   Error: $($_.Exception.Message)"
    $testResults += "1️⃣ Register Temporary User: ❌ NOT WORKING"
}

Write-Host ""

# Test 2: Validate Existing Session
if ($sessionId) {
    Write-Host "Testing 2️⃣ Validate Existing Session..."
    try {
        $response = Invoke-RestMethod -Method GET -Uri "$baseUri/api/v1/temp-user/validate/$sessionId"
        Write-Host "✅ Status: WORKING"
        Write-Host "   Valid: $($response.valid)"
        Write-Host "   User: $($response.name)"
        $testResults += "2️⃣ Validate Existing Session: ✅ WORKING"
    } catch {
        Write-Host "❌ Status: NOT WORKING"
        Write-Host "   Error: $($_.Exception.Message)"
        $testResults += "2️⃣ Validate Existing Session: ❌ NOT WORKING"
    }
} else {
    Write-Host "⏭️  Skipping 2️⃣ Validate Session (no session from test 1)"
    $testResults += "2️⃣ Validate Existing Session: ⏭️ SKIPPED"
}

Write-Host ""

# Test 3: Get Machine Product Catalog
Write-Host "Testing 3️⃣ Get Machine Product Catalog..."
try {
    $response = Invoke-RestMethod -Method GET -Uri "$baseUri/api/v1/machines/1/products"
    Write-Host "✅ Status: WORKING"
    Write-Host "   Products found: $($response.products.Count)"
    $response.products | ForEach-Object {
        Write-Host "   - $($_.itemName) (Slot $($_.slotId)): ₹$($_.price) - Stock: $($_.availableQty)"
    }
    $testResults += "3️⃣ Get Machine Product Catalog: ✅ WORKING"
} catch {
    Write-Host "❌ Status: NOT WORKING"
    Write-Host "   Error: $($_.Exception.Message)"
    $testResults += "3️⃣ Get Machine Product Catalog: ❌ NOT WORKING"
}

Write-Host ""

# Test 4: Initialize Shopping Cart
if ($sessionId) {
    Write-Host "Testing 4️⃣ Initialize Shopping Cart..."
    try {
        $body = @{
            sessionId = $sessionId
            machineId = 1
        } | ConvertTo-Json
        
        $response = Invoke-RestMethod -Method POST -Uri "$baseUri/api/v1/cart/init" -ContentType "application/json" -Body $body
        $cartId = $response.cartId
        
        Write-Host "✅ Status: WORKING"
        Write-Host "   Cart ID: $cartId"
        Write-Host "   Status: $($response.status)"
        $testResults += "4️⃣ Initialize Shopping Cart: ✅ WORKING"
    } catch {
        Write-Host "❌ Status: NOT WORKING"
        Write-Host "   Error: $($_.Exception.Message)"
        $testResults += "4️⃣ Initialize Shopping Cart: ❌ NOT WORKING"
    }
} else {
    Write-Host "⏭️  Skipping 4️⃣ Initialize Cart (no session from test 1)"
    $testResults += "4️⃣ Initialize Shopping Cart: ⏭️ SKIPPED"
}

Write-Host ""

# Test 5: Add Items to Cart
if ($cartId) {
    Write-Host "Testing 5️⃣ Add Items to Cart..."
    try {
        $body = @{
            cartId = $cartId
            itemId = 3
            quantity = 2
        } | ConvertTo-Json
        
        $response = Invoke-RestMethod -Method POST -Uri "$baseUri/api/v1/cart/items/add" -ContentType "application/json" -Body $body
        
        Write-Host "✅ Status: WORKING"
        Write-Host "   Total Pieces: $($response.totalPieces)"
        Write-Host "   Total Amount: ₹$($response.totalAmount)"
        $testResults += "5️⃣ Add Items to Cart: ✅ WORKING"
    } catch {
        Write-Host "❌ Status: NOT WORKING"
        Write-Host "   Error: $($_.Exception.Message)"
        $testResults += "5️⃣ Add Items to Cart: ❌ NOT WORKING"
    }
} else {
    Write-Host "⏭️  Skipping 5️⃣ Add Items (no cart from test 4)"
    $testResults += "5️⃣ Add Items to Cart: ⏭️ SKIPPED"
}

Write-Host ""

# Test 6: View Cart Contents
if ($cartId) {
    Write-Host "Testing 6️⃣ View Cart Contents..."
    try {
        $response = Invoke-RestMethod -Method GET -Uri "$baseUri/api/v1/cart/$cartId"
        
        Write-Host "✅ Status: WORKING"
        Write-Host "   Cart ID: $($response.cartId)"
        Write-Host "   Status: $($response.status)"
        Write-Host "   Total Items: $($response.totalPieces)"
        Write-Host "   Total Amount: ₹$($response.totalAmount)"
        $testResults += "6️⃣ View Cart Contents: ✅ WORKING"
    } catch {
        Write-Host "❌ Status: NOT WORKING"
        Write-Host "   Error: $($_.Exception.Message)"
        $testResults += "6️⃣ View Cart Contents: ❌ NOT WORKING"
    }
} else {
    Write-Host "⏭️  Skipping 6️⃣ View Cart (no cart from test 4)"
    $testResults += "6️⃣ View Cart Contents: ⏭️ SKIPPED"
}

Write-Host "`n=== Test Summary ==="
$testResults | ForEach-Object { Write-Host $_ }

# Store results for documentation update
$testResults | Out-File -FilePath "test-results.txt" -Encoding UTF8
Write-Host "`nResults saved to test-results.txt"
