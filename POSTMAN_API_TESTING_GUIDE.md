# Complete API Testing Guide - Travel Management Microservices

**Base URL (API Gateway):** `http://localhost:8080`

All requests should go through the API Gateway. The Gateway routes requests to the appropriate microservices.

---

## 📋 Testing Order (Complete Flow)

### **STEP 1: User Management** (User Service)

#### 1.1 Register a New User (Customer)
```http
POST http://localhost:8080/api/register
Content-Type: application/json

{
  "username": "john_doe",
  "email": "john.doe@example.com",
  "password": "password123",
  "role": "CUSTOMER",
  "contactNumber": "1234567890"
}
```

**Expected Response:**
```json
{
  "success": true,
  "message": "User registered successfully"
}
```

**Save the `userId` from the response (or get it from GET /api endpoint) - you'll need it for later steps!**

---

#### 1.2 Register a Hotel Manager
```http
POST http://localhost:8080/api/register/hm
Content-Type: application/json

{
  "username": "hotel_manager",
  "email": "manager@hotel.com",
  "password": "password123",
  "role": "HOTEL_MANAGER",
  "contactNumber": "9876543210"
}
```

---

#### 1.3 Register a Travel Agent
```http
POST http://localhost:8080/api/register/tm
Content-Type: application/json

{
  "username": "travel_agent",
  "email": "agent@travel.com",
  "password": "password123",
  "role": "TRAVEL_AGENT",
  "contactNumber": "5555555555"
}
```

---

#### 1.4 Login User
```http
POST http://localhost:8080/api/login
Content-Type: application/json

{
  "username": "john.doe@example.com",
  "password": "password123"
}
```

**Expected Response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```

**Save the token for authenticated requests (if needed later)!**

---

#### 1.5 Get All Users
```http
GET http://localhost:8080/api
```

---

#### 1.6 Get User by ID
```http
GET http://localhost:8080/api/{userId}
```

**Replace `{userId}` with the actual user ID (e.g., `1`)**

---

#### 1.7 Update User
```http
PUT http://localhost:8080/api/{userId}
Content-Type: application/json

{
  "username": "john_doe_updated",
  "email": "john.doe@example.com",
  "password": "password123",
  "role": "CUSTOMER",
  "contactNumber": "1234567890"
}
```

---

#### 1.8 Change Password
```http
PUT http://localhost:8080/api/change-password/{userId}
Content-Type: application/json

{
  "oldPassword": "password123",
  "newPassword": "newpassword123"
}
```

---

### **STEP 2: Package Service - Hotels** (Package Service)

#### 2.1 Create a Hotel
```http
POST http://localhost:8080/hotels
Content-Type: application/json

{
  "name": "Grand Hotel",
  "location": "Paris",
  "roomsAvailable": 50,
  "rating": 4.5,
  "pricePerNight": 150.0
}
```

**Expected Response:** Hotel object with `hotelId` - **SAVE THIS ID!**

---

#### 2.2 Get All Hotels
```http
GET http://localhost:8080/hotels
```

---

#### 2.3 Get Hotel by ID
```http
GET http://localhost:8080/hotels/{hotelId}
```

---

#### 2.4 Get Hotels by Location
```http
GET http://localhost:8080/hotels/location/Paris
```

---

#### 2.5 Update Hotel
```http
PUT http://localhost:8080/hotels/{hotelId}
Content-Type: application/json

{
  "name": "Grand Hotel Updated",
  "location": "Paris",
  "roomsAvailable": 45,
  "rating": 4.7,
  "pricePerNight": 160.0
}
```

---

#### 2.6 Delete Hotel
```http
DELETE http://localhost:8080/hotels/{hotelId}
```

---

### **STEP 3: Package Service - Flights** (Package Service)

#### 3.1 Create a Flight
```http
POST http://localhost:8080/flights
Content-Type: application/json

{
  "departureCity": "New York",
  "destinationCity": "Paris",
  "departureTime": "10:00:00",
  "arrivalTime": "18:30:00",
  "totalSeats": 200,
  "price": 500
}
```

**Expected Response:** Flight object with `id` - **SAVE THIS ID!**

---

#### 3.2 Get All Flights
```http
GET http://localhost:8080/flights
```

---

#### 3.3 Get Flight by ID
```http
GET http://localhost:8080/flights/{flightId}
```

---

#### 3.4 Search Flights
```http
GET http://localhost:8080/flights/search?departureCity=New York&destinationCity=Paris&departureTime=10:00:00
```

---

#### 3.5 Update Flight
```http
PUT http://localhost:8080/flights/{flightId}
Content-Type: application/json

{
  "departureCity": "New York",
  "destinationCity": "Paris",
  "departureTime": "11:00:00",
  "arrivalTime": "19:30:00",
  "totalSeats": 180,
  "price": 550
}
```

---

#### 3.6 Delete Flight
```http
DELETE http://localhost:8080/flights/{flightId}
```

---

### **STEP 4: Package Service - Travel Packages** (Package Service)

#### 4.1 Create a Travel Package
```http
POST http://localhost:8080/packages
Content-Type: application/json

{
  "name": "Paris Adventure",
  "description": "Explore the beautiful city of Paris"
}
```

**Expected Response:** Package object with `id` - **SAVE THIS ID!**

---

#### 4.2 Get All Packages
```http
GET http://localhost:8080/packages
```

---

#### 4.3 Get Package by ID
```http
GET http://localhost:8080/packages/{packageId}
```

---

#### 4.4 Get Packages by Name
```http
GET http://localhost:8080/packages/name/Paris Adventure
```

---

#### 4.5 Update Package
```http
PUT http://localhost:8080/packages/{packageId}
Content-Type: application/json

{
  "name": "Paris Adventure Deluxe",
  "description": "Premium Paris experience"
}
```

---

#### 4.6 Delete Package
```http
DELETE http://localhost:8080/packages/{packageId}
```

---

### **STEP 5: Package Service - Itineraries** (Package Service)

#### 5.1 Create an Itinerary
```http
POST http://localhost:8080/packages/itineraries/package/{travelPackageId}
Content-Type: application/json

{
  "dayNumber": 1,
  "description": "Day 1: Arrival and city tour"
}
```

**Expected Response:** Itinerary object with `id` - **SAVE THIS ID!**

---

#### 5.2 Get All Itineraries
```http
GET http://localhost:8080/packages/itineraries
```

---

#### 5.3 Get Itinerary by ID
```http
GET http://localhost:8080/packages/itineraries/{itineraryId}
```

---

#### 5.4 Get Itineraries by Package ID
```http
GET http://localhost:8080/packages/itineraries/package/{travelPackageId}
```

---

#### 5.5 Delete Itinerary
```http
DELETE http://localhost:8080/packages/itineraries/{itineraryId}
```

---

### **STEP 6: Booking Service - Hotel Bookings** (Booking Service)

#### 6.1 Book a Hotel
```http
POST http://localhost:8080/hotelBookings?userId={userId}&email={email}&hotelId={hotelId}&bookingDate=2025-12-20&quantity=2
Content-Type: application/json
```

**Example:**
```http
POST http://localhost:8080/hotelBookings?userId=1&email=john.doe@example.com&hotelId=1&bookingDate=2025-12-20&quantity=2
```

**Expected Response:** PaymentResponse with payment session details

---

#### 6.2 Get All Hotel Bookings
```http
GET http://localhost:8080/hotelBookings
```

---

#### 6.3 Get Hotel Booking by ID
```http
GET http://localhost:8080/hotelBookings/{bookingId}
```

---

#### 6.4 Update Hotel Booking
```http
PUT http://localhost:8080/hotelBookings/{bookingId}
Content-Type: application/json

{
  "userId": 1,
  "email": "john.doe@example.com",
  "hotelId": 1,
  "bookingDate": "2025-12-21",
  "quantity": 3
}
```

---

#### 6.5 Delete Hotel Booking
```http
DELETE http://localhost:8080/hotelBookings/{bookingId}
```

---

### **STEP 7: Booking Service - Flight Bookings** (Booking Service)

#### 7.1 Book a Flight
```http
POST http://localhost:8080/flightBookings?userId={userId}&email={email}&flightId={flightId}&flightDate=2025-12-20&quantity=1
Content-Type: application/json
```

**Example:**
```http
POST http://localhost:8080/flightBookings?userId=1&email=john.doe@example.com&flightId=1&flightDate=2025-12-20&quantity=1
```

**Expected Response:** PaymentResponse with payment session details

---

#### 7.2 Get All Flight Bookings
```http
GET http://localhost:8080/flightBookings
```

---

#### 7.3 Get Flight Booking by ID
```http
GET http://localhost:8080/flightBookings/{bookingId}
```

---

#### 7.4 Update Flight Booking
```http
PUT http://localhost:8080/flightBookings/{bookingId}
Content-Type: application/json

{
  "userId": 1,
  "email": "john.doe@example.com",
  "flightId": 1,
  "flightDate": "2025-12-21",
  "quantity": 2
}
```

---

#### 7.5 Delete Flight Booking
```http
DELETE http://localhost:8080/flightBookings/{bookingId}
```

---

### **STEP 8: Booking Service - Package Bookings** (Booking Service)

#### 8.1 Book a Package (Itinerary)
```http
POST http://localhost:8080/packageBookings?userId={userId}&email={email}&itineraryId={itineraryId}&bookingDate=2025-12-20&quantity=1
Content-Type: application/json
```

**Example:**
```http
POST http://localhost:8080/packageBookings?userId=1&email=john.doe@example.com&itineraryId=1&bookingDate=2025-12-20&quantity=1
```

**Expected Response:** PaymentResponse with payment session details

---

### **STEP 9: Payment Service** (Payment Service)

#### 9.1 Create Payment
```http
POST http://localhost:8080/api/payments/create
Content-Type: application/json

{
  "name": "Hotel Booking Payment",
  "amount": 30000,
  "currency": "usd",
  "userId": 1,
  "paymentType": "HOTEL_BOOKING",
  "bookingId": 1,
  "quantity": 2
}
```

**Payment Types:** `HOTEL_BOOKING`, `FLIGHT_BOOKING`, `PACKAGE_BOOKING`

**Expected Response:** PaymentResponse with Stripe session URL

---

#### 9.2 Create Payment Session (Alternative)
```http
POST http://localhost:8080/api/payments/session?userId=1&bookingId=1&quantity=2&paymentType=HOTEL_BOOKING
Content-Type: application/json

{
  "name": "Hotel Booking Payment",
  "amount": 30000,
  "currency": "usd"
}
```

---

#### 9.3 Get Payment by Session ID
```http
GET http://localhost:8080/api/payments/session/{sessionId}
```

**Replace `{sessionId}` with the session ID from the payment response**

---

### **STEP 10: Review Service** (Review Service)

#### 10.1 Add a Review
```http
POST http://localhost:8080/api/review/user/postReview
Content-Type: application/json

{
  "hotelId": 1,
  "userId": 1,
  "rating": 4.5,
  "comment": "Great hotel with excellent service!"
}
```

**Expected Response:** Review object with `reviewID` - **SAVE THIS ID!**

---

#### 10.2 Get All Reviews
```http
GET http://localhost:8080/api/review
```

---

#### 10.3 Get Review by ID
```http
GET http://localhost:8080/api/review/{reviewId}
```

---

#### 10.4 Get Reviews by Hotel ID
```http
GET http://localhost:8080/api/review/hotel/{hotelId}
```

---

#### 10.5 Get Reviews by User ID
```http
GET http://localhost:8080/api/review/user/{userId}
```

---

#### 10.6 Get Reviews with Rating Above
```http
GET http://localhost:8080/api/review/rating/above/4.0
```

---

#### 10.7 Get Average Rating for Hotel
```http
GET http://localhost:8080/api/review/hotel/{hotelId}/average-rating
```

---

#### 10.8 Update Review
```http
PUT http://localhost:8080/api/review/user/update/{reviewId}
Content-Type: application/json

{
  "hotelId": 1,
  "userId": 1,
  "rating": 5.0,
  "comment": "Updated: Absolutely fantastic experience!"
}
```

---

#### 10.9 Delete Review
```http
DELETE http://localhost:8080/api/review/user/delete/{reviewId}
```

---

## 🔑 Important Notes

1. **All requests go through API Gateway** at `http://localhost:8080`
2. **Save IDs** from responses - you'll need them for subsequent requests
3. **Date Format:** Use `YYYY-MM-DD` format (e.g., `2025-12-20`)
4. **Time Format:** Use `HH:mm:ss` format (e.g., `10:00:00`)
5. **Payment Amount:** Amounts are in cents (e.g., `30000` = $300.00)
6. **User ID:** Get from Step 1.1 or 1.5
7. **Hotel ID:** Get from Step 2.1
8. **Flight ID:** Get from Step 3.1
9. **Package ID:** Get from Step 4.1
10. **Itinerary ID:** Get from Step 5.1

## 🚀 Quick Test Sequence

For a quick end-to-end test, follow this minimal sequence:

1. **Register User** → Get `userId`
2. **Create Hotel** → Get `hotelId`
3. **Create Flight** → Get `flightId`
4. **Book Hotel** → Get `bookingId` and `sessionId`
5. **Create Payment** → Verify payment session
6. **Add Review** → Verify review created

---

## 📝 Postman Collection Import

A Postman Collection JSON file (`Travel_Microservices.postman_collection.json`) is available in the same directory. Import it into Postman for a pre-configured collection with all these requests!

---

**Happy Testing! 🎉**

