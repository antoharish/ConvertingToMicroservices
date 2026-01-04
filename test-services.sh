#!/bin/bash

# Microservices Testing Script
# This script tests all services endpoints through the API Gateway

GATEWAY_URL="http://localhost:8080"
EUREKA_URL="http://localhost:8761"

echo "=========================================="
echo "Microservices Testing Script"
echo "=========================================="
echo ""

# Colors for output
GREEN='\033[0;32m'
RED='\033[0;31m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Function to test endpoint
test_endpoint() {
    local method=$1
    local url=$2
    local data=$3
    local description=$4
    
    echo -n "Testing: $description ... "
    
    if [ "$method" == "GET" ]; then
        response=$(curl -s -w "\n%{http_code}" "$url")
    elif [ "$method" == "POST" ]; then
        response=$(curl -s -w "\n%{http_code}" -X POST -H "Content-Type: application/json" -d "$data" "$url")
    elif [ "$method" == "PUT" ]; then
        response=$(curl -s -w "\n%{http_code}" -X PUT -H "Content-Type: application/json" -d "$data" "$url")
    elif [ "$method" == "DELETE" ]; then
        response=$(curl -s -w "\n%{http_code}" -X DELETE "$url")
    fi
    
    http_code=$(echo "$response" | tail -n1)
    body=$(echo "$response" | sed '$d')
    
    if [ "$http_code" -ge 200 ] && [ "$http_code" -lt 300 ]; then
        echo -e "${GREEN}✓ PASS${NC} (HTTP $http_code)"
        return 0
    else
        echo -e "${RED}✗ FAIL${NC} (HTTP $http_code)"
        echo "  Response: $body"
        return 1
    fi
}

# Check if services are running
echo "Checking Eureka Server..."
if curl -s "$EUREKA_URL" > /dev/null; then
    echo -e "${GREEN}✓ Eureka Server is running${NC}"
else
    echo -e "${RED}✗ Eureka Server is not running${NC}"
    echo "Please start Eureka Server first!"
    exit 1
fi

echo ""
echo "Checking API Gateway..."
if curl -s "$GATEWAY_URL" > /dev/null 2>&1; then
    echo -e "${GREEN}✓ API Gateway is running${NC}"
else
    echo -e "${RED}✗ API Gateway is not running${NC}"
    echo "Please start API Gateway first!"
    exit 1
fi

echo ""
echo "=========================================="
echo "Testing User Service"
echo "=========================================="

# Test User Registration
test_endpoint "POST" "$GATEWAY_URL/api/register" \
    '{"username":"testuser","email":"test@example.com","password":"password123","contactNumber":"1234567890"}' \
    "User Registration"

# Test User Login
test_endpoint "POST" "$GATEWAY_URL/api/login" \
    '{"username":"testuser","password":"password123"}' \
    "User Login"

# Test Get All Users
test_endpoint "GET" "$GATEWAY_URL/api" \
    "" \
    "Get All Users"

echo ""
echo "=========================================="
echo "Testing Package Service"
echo "=========================================="

# Test Get All Packages
test_endpoint "GET" "$GATEWAY_URL/packages" \
    "" \
    "Get All Packages"

# Test Get All Hotels
test_endpoint "GET" "$GATEWAY_URL/hotels" \
    "" \
    "Get All Hotels"

# Test Get All Flights
test_endpoint "GET" "$GATEWAY_URL/flights" \
    "" \
    "Get All Flights"

# Test Get All Activities
test_endpoint "GET" "$GATEWAY_URL/activities" \
    "" \
    "Get All Activities"

echo ""
echo "=========================================="
echo "Testing Review Service"
echo "=========================================="

# Test Get All Reviews
test_endpoint "GET" "$GATEWAY_URL/api/review" \
    "" \
    "Get All Reviews"

echo ""
echo "=========================================="
echo "Testing Booking Service"
echo "=========================================="

# Test Get All Flight Bookings
test_endpoint "GET" "$GATEWAY_URL/flightBookings" \
    "" \
    "Get All Flight Bookings"

# Test Get All Hotel Bookings
test_endpoint "GET" "$GATEWAY_URL/hotelBookings" \
    "" \
    "Get All Hotel Bookings"

echo ""
echo "=========================================="
echo "Testing Payment Service"
echo "=========================================="

# Test Payment Service (will fail without Stripe key, but endpoint should be accessible)
test_endpoint "GET" "$GATEWAY_URL/api/payments/session/test123" \
    "" \
    "Get Payment by Session ID (will fail but endpoint exists)"

echo ""
echo "=========================================="
echo "Testing Complete!"
echo "=========================================="
echo ""
echo "Note: Some endpoints may fail if:"
echo "  - Required data doesn't exist in database"
echo "  - Stripe key is not configured (for payment service)"
echo "  - Services are not fully started"
echo ""
echo "Check Eureka Dashboard at: $EUREKA_URL"
echo "All services should be registered there."

