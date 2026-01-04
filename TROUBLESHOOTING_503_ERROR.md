# Troubleshooting 503 Service Unavailable Error

## Problem
Getting `503 Service Unavailable` when calling booking-service endpoints through API Gateway.

## Root Causes
1. **Service Not Running** - booking-service is not started
2. **Service Not Registered with Eureka** - Service started but not registered
3. **Port Mismatch** - Service running on wrong port
4. **Eureka Not Running** - Eureka server is down
5. **Network Issues** - Services can't communicate

## Step-by-Step Fix

### Step 1: Verify Eureka Server is Running
1. Open browser: `http://localhost:8761`
2. Check if you see the Eureka dashboard
3. Look for `booking-service` in the "Instances currently registered with Eureka" section

**If Eureka is not running:**
```bash
cd microservices/eureka-server
mvn spring-boot:run
```

### Step 2: Verify booking-service is Running
Check if booking-service is running in IntelliJ or terminal.

**To start booking-service:**
```bash
cd microservices/booking-service
mvn spring-boot:run
```

**Or in IntelliJ:**
- Run `BookingServiceApplication.java`

### Step 3: Check Service Registration
After starting booking-service, wait 30-60 seconds, then:
1. Go to `http://localhost:8761`
2. Look for `BOOKING-SERVICE` (or `booking-service`) in the registered services
3. Click on it to see the instance details

**If service is not registered:**
- Check booking-service logs for Eureka registration errors
- Verify `application.yml` has correct Eureka configuration:
  ```yaml
  eureka:
    client:
      service-url:
        defaultZone: http://localhost:8761/eureka/
      fetch-registry: true
      register-with-eureka: true
  ```

### Step 4: Check Port Configuration
Verify booking-service is running on the correct port:
- **Config says:** Port `8086`
- **Check logs:** Should say "Tomcat started on port(s): 8086"

**If port mismatch:**
- Check if port 8086 is already in use
- Update `application.yml` if needed

### Step 5: Verify API Gateway Can See the Service
1. Check API Gateway logs for service discovery errors
2. Verify API Gateway is also registered with Eureka
3. Restart API Gateway if needed

### Step 6: Check Service Health
Try calling booking-service directly (bypassing Gateway):
```http
GET http://localhost:8086/hotelBookings
```

**If direct call works but Gateway doesn't:**
- API Gateway service discovery issue
- Restart API Gateway

**If direct call fails:**
- booking-service has internal issues
- Check booking-service logs for errors

## Quick Checklist

- [ ] Eureka Server is running on port 8761
- [ ] booking-service is running on port 8086
- [ ] booking-service is registered in Eureka dashboard
- [ ] API Gateway is running on port 8080
- [ ] API Gateway is registered in Eureka
- [ ] All services can reach Eureka (no firewall blocking)
- [ ] No port conflicts

## Common Error Messages

### "Connection refused"
- Service is not running
- Wrong port number
- Firewall blocking

### "Service not found in registry"
- Service not registered with Eureka
- Service name mismatch
- Eureka server not accessible

### "Load balancer does not have available server"
- Service registered but unhealthy
- Service crashed after registration
- Network connectivity issues

## Test After Fix

1. **Check Eureka Dashboard:**
   ```
   http://localhost:8761
   ```
   Should see `BOOKING-SERVICE` listed

2. **Test Direct Service Call:**
   ```http
   GET http://localhost:8086/hotelBookings
   ```

3. **Test Through Gateway:**
   ```http
   GET http://localhost:8080/hotelBookings
   ```

## Still Not Working?

1. **Restart All Services in Order:**
   - Eureka Server
   - Config Server (optional)
   - API Gateway
   - booking-service
   - Other services

2. **Check Logs:**
   - booking-service logs for startup errors
   - API Gateway logs for routing errors
   - Eureka logs for registration issues

3. **Verify Database:**
   - MySQL is running
   - `booking_db` database exists
   - Connection credentials are correct

