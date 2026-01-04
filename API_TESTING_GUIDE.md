# API Testing Guide - Microservices Architecture

## Service Endpoints Verification

### Prerequisites
1. Start Eureka Server (port 8761)
2. Start Config Server (port 8888)
3. Start API Gateway (port 8080)
4. Start all microservices

### All requests should go through API Gateway: `http://localhost:8080`

---

## 1. User Service APIs

### Register User
```bash
POST http://localhost:8080/api/register
Content-Type: application/json

{
  "username": "testuser",
  "email": "test@example.com",
  "password": "password123",
  "contactNumber": "1234567890"
}
```

### Login
```bash
POST http://localhost:8080/api/login
Content-Type: application/json

{
  "username": "testuser",
  "password": "password123"
}
```

### Get User by ID
```bash
GET http://localhost:8080/api/{id}
```

### Get All Users
```bash
GET http://localhost:8080/api
```

### Update User
```bash
PUT http://localhost:8080/api/{id}
Content-Type: application/json

{
  "username": "updateduser",
  "email": "updated@example.com"
}
```

### Change Password
```bash
PUT http://localhost:8080/api/change-password/{id}
Content-Type: application/json

{
  "oldPassword": "password123",
  "newPassword": "newpassword123"
}
```

---

## 2. Package Service APIs

### Create Package
```bash
POST http://localhost:8080/packages/createPackages
Content-Type: application/json

{
  "name": "Summer Package",
  "price": 5000,
  "noOfDays": 5,
  "noOfPeople": 2,
  "location": "Goa",
  "startDate": "2024-06-01",
  "endDate": "2024-06-05",
  "packagesCreated": 10
}
```

### Get All Packages
```bash
GET http://localhost:8080/packages
```

### Get Package by ID
```bash
GET http://localhost:8080/packages/{id}/ta
```

### Search Packages
```bash
GET http://localhost:8080/packages/searchPackage?startDate=2024-06-01&endDate=2024-06-30&location=Goa&noOfPeople=2
```

### Create Hotel
```bash
POST http://localhost:8080/hotels
Content-Type: application/json

{
  "name": "Grand Hotel",
  "location": "Goa",
  "roomsAvailable": 50,
  "rating": 4.5,
  "pricePerNight": 2000
}
```

### Get Hotel by ID
```bash
GET http://localhost:8080/hotels/{id}
```

### Get Hotels by Location
```bash
GET http://localhost:8080/hotels/location/{location}
```

### Create Flight
```bash
POST http://localhost:8080/flights
Content-Type: application/json

{
  "departureCity": "Mumbai",
  "destinationCity": "Goa",
  "departureTime": "10:00",
  "arrivalTime": "11:30",
  "totalSeats": 180,
  "price": 5000
}
```

### Get All Flights
```bash
GET http://localhost:8080/flights
```

### Search Flights
```bash
GET http://localhost:8080/flights/search?departureCity=Mumbai&destinationCity=Goa&departureTime=10:00
```

### Get Hotel Availability
```bash
GET http://localhost:8080/hotel-availability?location=Goa&date=2024-06-01
```

### Create Itinerary
```bash
POST http://localhost:8080/itineraries?userId=1&packageId=1
```

### Get Itinerary by ID
```bash
GET http://localhost:8080/itineraries/{id}
```

### Create Activity
```bash
POST http://localhost:8080/activities
Content-Type: application/json

{
  "name": "Water Sports",
  "description": "Jet skiing and parasailing",
  "price": 2000,
  "location": "Goa"
}
```

---

## 3. Review Service APIs

### Add Review
```bash
POST http://localhost:8080/api/review/user/postReview
Content-Type: application/json

{
  "hotelId": 1,
  "userId": 1,
  "rating": 4.5,
  "comment": "Great hotel with excellent service"
}
```

### Get All Reviews
```bash
GET http://localhost:8080/api/review
```

### Get Reviews by Hotel ID
```bash
GET http://localhost:8080/api/review/hotel/{hotelId}
```

### Get Reviews by User ID
```bash
GET http://localhost:8080/api/review/user/{userId}
```

### Get Average Rating
```bash
GET http://localhost:8080/api/review/hotel/{hotelId}/average-rating
```

### Update Review
```bash
PUT http://localhost:8080/api/review/user/update/{id}
Content-Type: application/json

{
  "rating": 5.0,
  "comment": "Updated review"
}
```

---

## 4. Booking Service APIs

### Book Flight
```bash
POST http://localhost:8080/flightBookings?userId=1&email=test@example.com&flightId=1&flightDate=2024-06-01&quantity=2
```

### Get All Flight Bookings
```bash
GET http://localhost:8080/flightBookings
```

### Get Flight Booking by ID
```bash
GET http://localhost:8080/flightBookings/{id}
```

### Book Hotel
```bash
POST http://localhost:8080/hotelBookings?userId=1&email=test@example.com&hotelId=1&bookingDate=2024-06-01&quantity=2
```

### Get All Hotel Bookings
```bash
GET http://localhost:8080/hotelBookings
```

### Book Package/Itinerary
```bash
POST http://localhost:8080/packageBookings?userId=1&email=test@example.com&itineraryId=1&bookingDate=2024-06-01&quantity=1
```

---

## 5. Payment Service APIs

### Create Payment Session
```bash
POST http://localhost:8080/api/payments/create
Content-Type: application/json

{
  "name": "Flight Booking",
  "amount": 100000,
  "currency": "INR",
  "userId": 1,
  "paymentType": "FLIGHT",
  "bookingId": 1,
  "quantity": 2
}
```

### Get Payment by Session ID
```bash
GET http://localhost:8080/api/payments/session/{sessionId}
```

---

## Service Health Checks

### Eureka Dashboard
```
http://localhost:8761
```

### Check Registered Services
All services should appear in Eureka dashboard:
- user-service (port 8081)
- payment-service (port 8082)
- review-service (port 8083)
- package-service (port 8084)
- booking-service (port 8085)
- api-gateway (port 8080)

---

## Common Issues & Solutions

### 1. Service Not Registering with Eureka
- Check Eureka server is running
- Verify `eureka.client.service-url.defaultZone` in application.yml
- Ensure `@EnableDiscoveryClient` is present

### 2. Feign Client Calls Failing
- Verify target service is registered with Eureka
- Check endpoint paths match exactly
- Ensure `@EnableFeignClients` is present

### 3. Config Server Not Loading
- Verify Config Server is running
- Check `spring.config.import` in application.yml
- Ensure config files exist in config-server

### 4. Database Connection Issues
- Verify MySQL is running
- Check database names match in application.yml
- Ensure databases are created

### 5. Gateway Routing Issues
- Verify service names match in gateway routes
- Check predicates match request paths
- Ensure services are registered with Eureka

---

## Testing Flow Example

1. **Register User**
   ```bash
   POST /api/register
   ```

2. **Login**
   ```bash
   POST /api/login
   # Save the token
   ```

3. **Create Package**
   ```bash
   POST /packages/createPackages
   ```

4. **Create Hotel**
   ```bash
   POST /hotels
   ```

5. **Create Flight**
   ```bash
   POST /flights
   ```

6. **Create Itinerary**
   ```bash
   POST /itineraries?userId=1&packageId=1
   ```

7. **Book Flight**
   ```bash
   POST /flightBookings?userId=1&email=test@example.com&flightId=1&flightDate=2024-06-01&quantity=2
   # Returns payment session URL
   ```

8. **Add Review**
   ```bash
   POST /api/review/user/postReview
   ```

---

## Notes

- All endpoints are accessible through API Gateway at port 8080
- Services communicate via Feign clients using service names
- Database per service ensures isolation
- JWT tokens are generated by user-service
- Payment processing uses Stripe (configure secret key in config)

