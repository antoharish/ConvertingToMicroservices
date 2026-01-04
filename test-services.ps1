Start-Sleep -Seconds 60

# Microservices Testing Script for PowerShell
# This script tests all services endpoints through the API Gateway

$GATEWAY_URL = "http://localhost:8080"
$EUREKA_URL = "http://localhost:8761"

Write-Host "==========================================" -ForegroundColor Cyan
Write-Host "Microservices Testing Script" -ForegroundColor Cyan
Write-Host "==========================================" -ForegroundColor Cyan
Write-Host ""

# Function to test endpoint
function Test-Endpoint {
    param(
        [string]$Method,
        [string]$Url,
        [string]$Data = $null,
        [string]$Description
    )
    
    Write-Host "Testing: $Description ... " -NoNewline
    
    try {
        $headers = @{
            "Content-Type" = "application/json"
        }
        
        if ($Method -eq "GET") {
            $response = Invoke-WebRequest -Uri $Url -Method GET -ErrorAction Stop
        }
        elseif ($Method -eq "POST") {
            $response = Invoke-WebRequest -Uri $Url -Method POST -Headers $headers -Body $Data -ErrorAction Stop
        }
        elseif ($Method -eq "PUT") {
            $response = Invoke-WebRequest -Uri $Url -Method PUT -Headers $headers -Body $Data -ErrorAction Stop
        }
        elseif ($Method -eq "DELETE") {
            $response = Invoke-WebRequest -Uri $Url -Method DELETE -ErrorAction Stop
        }
        
        if ($response.StatusCode -ge 200 -and $response.StatusCode -lt 300) {
            Write-Host "✓ PASS" -ForegroundColor Green -NoNewline
            Write-Host " (HTTP $($response.StatusCode))"
            return $true
        }
        else {
            Write-Host "✗ FAIL" -ForegroundColor Red -NoNewline
            Write-Host " (HTTP $($response.StatusCode))"
            return $false
        }
    }
    catch {
        Write-Host "✗ FAIL" -ForegroundColor Red -NoNewline
        Write-Host " (Error: $($_.Exception.Message))"
        return $false
    }
} # Added closing brace for Test-Endpoint function

# Check if services are running
Write-Host "Checking Eureka Server..." -ForegroundColor Yellow
try {
    $null = Invoke-WebRequest -Uri $EUREKA_URL -ErrorAction Stop
    Write-Host "✓ Eureka Server is running" -ForegroundColor Green
}
catch {
    Write-Host "✗ Eureka Server is not running" -ForegroundColor Red
    Write-Host "Please start Eureka Server first!" -ForegroundColor Yellow
    exit 1
}

Write-Host ""
Write-Host "Checking API Gateway..." -ForegroundColor Yellow
try {
    # Test raw TCP connection to the API Gateway port
    $gatewayHost = ([uri]$GATEWAY_URL).Host
    $gatewayPort = ([uri]$GATEWAY_URL).Port
    Write-Host "Attempting TCP connection to ${gatewayHost}:${gatewayPort}..." -NoNewline
    $tcpTest = Test-NetConnection -ComputerName $gatewayHost -Port $gatewayPort -ErrorAction SilentlyContinue
    if ($tcpTest.TcpTestSucceeded) {
        Write-Host "✓ TCP connection successful" -ForegroundColor Green
    } else {
        Write-Host "✗ TCP connection failed" -ForegroundColor Red
        Write-Host "Error: $($tcpTest.Error)" -ForegroundColor Red
        Write-Host "Please ensure API Gateway is running and accessible on ${gatewayHost}:${gatewayPort}!" -ForegroundColor Yellow
        exit 1
    }

    $null = Invoke-WebRequest -Uri $GATEWAY_URL -ErrorAction Stop
    Write-Host "✓ API Gateway is running" -ForegroundColor Green
}
catch {
    Write-Host "✗ API Gateway is not running" -ForegroundColor Red
    Write-Host "Please start API Gateway first!" -ForegroundColor Yellow
    exit 1
}

Write-Host ""
Write-Host "==========================================" -ForegroundColor Cyan
Write-Host "Testing User Service" -ForegroundColor Cyan
Write-Host "==========================================" -ForegroundColor Cyan

# Test User Registration
$registerData = @{
    username = "testuser"
    email = "test@example.com"
    password = "password123"
    contactNumber = "1234567890"
} | ConvertTo-Json

Test-Endpoint -Method "POST" -Url "$GATEWAY_URL/api/register" -Data $registerData -Description "User Registration"

# Test User Login
$loginData = @{
    username = "testuser"
    password = "password123"
} | ConvertTo-Json

Test-Endpoint -Method "POST" -Url "$GATEWAY_URL/api/login" -Data $loginData -Description "User Login"

# Test Get All Users
Test-Endpoint -Method "GET" -Url "$GATEWAY_URL/api" -Description "Get All Users"

Write-Host ""
Write-Host "==========================================" -ForegroundColor Cyan
Write-Host "Testing Package Service" -ForegroundColor Cyan
Write-Host "==========================================" -ForegroundColor Cyan

# Test Get All Packages
Test-Endpoint -Method "GET" -Url "$GATEWAY_URL/packages" -Description "Get All Packages"

# Test Get All Hotels
Test-Endpoint -Method "GET" -Url "$GATEWAY_URL/hotels" -Description "Get All Hotels"

# Test Get All Flights
Test-Endpoint -Method "GET" -Url "$GATEWAY_URL/flights" -Description "Get All Flights"

# Test Get All Activities
Test-Endpoint -Method "GET" -Url "$GATEWAY_URL/activities" -Description "Get All Activities"

Write-Host ""
Write-Host "==========================================" -ForegroundColor Cyan
Write-Host "Testing Review Service" -ForegroundColor Cyan
Write-Host "==========================================" -ForegroundColor Cyan

# Test Get All Reviews
Test-Endpoint -Method "GET" -Url "$GATEWAY_URL/api/review" -Description "Get All Reviews"

Write-Host ""
Write-Host "==========================================" -ForegroundColor Cyan
Write-Host "Testing Booking Service" -ForegroundColor Cyan
Write-Host "==========================================" -ForegroundColor Cyan

# Test Get All Flight Bookings
Test-Endpoint -Method "GET" -Url "$GATEWAY_URL/flightBookings" -Description "Get All Flight Bookings"

# Test Get All Hotel Bookings
Test-Endpoint -Method "GET" -Url "$GATEWAY_URL/hotelBookings" -Description "Get All Hotel Bookings"

Write-Host ""
Write-Host "==========================================" -ForegroundColor Cyan
Write-Host "Testing Payment Service" -ForegroundColor Cyan
Write-Host "==========================================" -ForegroundColor Cyan

# Test Payment Service (will fail without Stripe key, but endpoint should be accessible)
Test-Endpoint -Method "GET" -Url "$GATEWAY_URL/api/payments/session/test123" -Description "Get Payment by Session ID (will fail but endpoint exists)"

Write-Host ""
Write-Host "==========================================" -ForegroundColor Cyan
Write-Host "Testing Complete!" -ForegroundColor Cyan
Write-Host "==========================================" -ForegroundColor Cyan
Write-Host ""
Write-Host "Note: Some endpoints may fail if:" -ForegroundColor Yellow
Write-Host "  - Required data doesn''t exist in database" -ForegroundColor Yellow
Write-Host "  - Stripe key is not configured (for payment service)" -ForegroundColor Yellow
Write-Host "  - Services are not fully started" -ForegroundColor Yellow
Write-Host ""
Write-Host "Check Eureka Dashboard at: $EUREKA_URL" -ForegroundColor Cyan
Write-Host "All services should be registered there." -ForegroundColor Cyan