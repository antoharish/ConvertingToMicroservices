# Quick Start Guide - Testing All Services

## Prerequisites Check

Before testing, ensure:
1. ✅ Java 21 installed
2. ✅ Maven installed
3. ✅ MySQL running on localhost:3306
4. ✅ Ports 8761, 8888, 8080-8085 available

## Step 1: Create Databases

Run these SQL commands in MySQL:

```sql
CREATE DATABASE IF NOT EXISTS user_db;
CREATE DATABASE IF NOT EXISTS payment_db;
CREATE DATABASE IF NOT EXISTS review_db;
CREATE DATABASE IF NOT EXISTS package_db;
CREATE DATABASE IF NOT EXISTS booking_db;
```

## Step 2: Start Services (In Order)

### Terminal 1: Eureka Server
```bash
cd microservices/eureka-server
mvn spring-boot:run
```
Wait for: "Started EurekaServerApplication"

### Terminal 2: Config Server
```bash
cd microservices/config-server
mvn spring-boot:run
```
Wait for: "Started ConfigServerApplication"

### Terminal 3: API Gateway
```bash
cd microservices/api-gateway
mvn spring-boot:run
```
Wait for: "Started ApiGatewayApplication"

### Terminal 4: User Service
```bash
cd microservices/user-service
mvn spring-boot:run
```

### Terminal 5: Payment Service
```bash
cd microservices/payment-service
mvn spring-boot:run
```

### Terminal 6: Review Service
```bash
cd microservices/review-service
mvn spring-boot:run
```

### Terminal 7: Package Service
```bash
cd microservices/package-service
mvn spring-boot:run
```

### Terminal 8: Booking Service
```bash
cd microservices/booking-service
mvn spring-boot:run
```

## Step 3: Verify Services

### Check Eureka Dashboard
Open browser: http://localhost:8761

You should see all services registered:
- user-service
- payment-service
- review-service
- package-service
- booking-service
- api-gateway
- config-server

### Run Test Scripts

**Windows (PowerShell):**
```powershell
cd microservices
.\test-services.ps1
```

**Linux/Mac:**
```bash
cd microservices
chmod +x test-services.sh
./test-services.sh
```

## Step 4: Manual API Testing

### Test User Registration
```bash
curl -X POST http://localhost:8080/api/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "email": "test@example.com",
    "password": "password123",
    "contactNumber": "1234567890"
  }'
```

### Test User Login
```bash
curl -X POST http://localhost:8080/api/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "password": "password123"
  }'
```

### Test Get All Packages
```bash
curl http://localhost:8080/packages
```

### Test Get All Hotels
```bash
curl http://localhost:8080/hotels
```

### Test Get All Reviews
```bash
curl http://localhost:8080/api/review
```

## Expected Results

✅ All services should start without errors
✅ All services should register with Eureka
✅ API Gateway should route requests correctly
✅ Endpoints should return HTTP 200/201 for successful operations
✅ Feign clients should communicate between services

## Troubleshooting

### Service Not Starting
- Check if port is already in use
- Verify database connection
- Check application.yml configuration

### Service Not Registering with Eureka
- Verify Eureka server is running
- Check eureka.client.service-url.defaultZone
- Ensure @EnableDiscoveryClient is present

### API Gateway Not Routing
- Verify service is registered in Eureka
- Check gateway route predicates
- Ensure service name matches

### Feign Client Failing
- Verify target service is running
- Check endpoint path matches exactly
- Ensure @EnableFeignClients is present

## Success Criteria

✅ All 8 services start successfully
✅ All services visible in Eureka dashboard
✅ API Gateway routes requests correctly
✅ User registration and login work
✅ CRUD operations work for all services
✅ Inter-service communication works

