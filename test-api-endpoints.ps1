$headers = @{
    "Content-Type" = "application/json"
}

# Test Intermediate Server Registration
Write-Host "Testing Intermediate Server Registration (POST http://localhost:3000/v1/auth/register)..." -ForegroundColor Yellow
try {
    $registerBody = @{
        name = "New Backend User"
        email = "n11ewbackuser@example.com"
        password = "password123"
    } | ConvertTo-Json
    
    $registerResponse = Invoke-RestMethod -Uri "http://localhost:3000/v1/auth/register" -Method Post -Body $registerBody -Headers $headers
    Write-Host "✓ Registration successful!" -ForegroundColor Green
    Write-Host ($registerResponse | ConvertTo-Json -Depth 3)
} catch {
    Write-Host "✗ Registration failed: $($_.Exception.Message)" -ForegroundColor Red
    if ($_.Exception.Response) {
        $reader = New-Object System.IO.StreamReader($_.Exception.Response.GetResponseStream())
        $responseBody = $reader.ReadToEnd()
        Write-Host "Response: $responseBody" -ForegroundColor Red
    }
}

Write-Host "`n"

# Test Backend Login  
Write-Host "Testing Backend Login (POST http://localhost:8080/api/v1/auth/login)..." -ForegroundColor Yellow
try {
    $loginBody = @{
        email = "admin@vending.com"
        password = "password123"
    } | ConvertTo-Json
    
    $loginResponse = Invoke-RestMethod -Uri "http://localhost:8080/api/v1/auth/login" -Method Post -Body $loginBody -Headers $headers
    Write-Host "✓ Login successful!" -ForegroundColor Green
    Write-Host ($loginResponse | ConvertTo-Json -Depth 3)
} catch {
    Write-Host "✗ Login failed: $($_.Exception.Message)" -ForegroundColor Red
    if ($_.Exception.Response) {
        $reader = New-Object System.IO.StreamReader($_.Exception.Response.GetResponseStream())
        $responseBody = $reader.ReadToEnd()
        Write-Host "Response: $responseBody" -ForegroundColor Red
    }
}

Write-Host "`n"

# Test Intermediate Server Registration
Write-Host "Testing Intermediate Server Registration (POST http://localhost:3000/v1/auth/register)..." -ForegroundColor Yellow
try {
    $registerBody = @{
        name = "New Intermediate User"
        email = "newintuser@example.com"
        password = "password123"
    } | ConvertTo-Json
    
    $registerResponse = Invoke-RestMethod -Uri "http://localhost:3000/v1/auth/register" -Method Post -Body $registerBody -Headers $headers
    Write-Host "✓ Registration successful!" -ForegroundColor Green
    Write-Host ($registerResponse | ConvertTo-Json -Depth 3)
} catch {
    Write-Host "✗ Registration failed: $($_.Exception.Message)" -ForegroundColor Red
    if ($_.Exception.Response) {
        $reader = New-Object System.IO.StreamReader($_.Exception.Response.GetResponseStream())
        $responseBody = $reader.ReadToEnd()
        Write-Host "Response: $responseBody" -ForegroundColor Red
    }
}

Write-Host "`n"

# Test Intermediate Server Login
Write-Host "Testing Intermediate Server Login (POST http://localhost:3000/v1/auth/login)..." -ForegroundColor Yellow
try {
    $loginBody = @{
        email = "admin@vending.com"
        password = "password123"
    } | ConvertTo-Json
    
    $loginResponse = Invoke-RestMethod -Uri "http://localhost:3000/v1/auth/login" -Method Post -Body $loginBody -Headers $headers
    Write-Host "✓ Login successful!" -ForegroundColor Green
    Write-Host ($loginResponse | ConvertTo-Json -Depth 3)
} catch {
    Write-Host "✗ Login failed: $($_.Exception.Message)" -ForegroundColor Red
    if ($_.Exception.Response) {
        $reader = New-Object System.IO.StreamReader($_.Exception.Response.GetResponseStream())
        $responseBody = $reader.ReadToEnd()
        Write-Host "Response: $responseBody" -ForegroundColor Red
    }
}