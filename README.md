# Travel Management Microservices Architecture

## Overview

This is a fully functional microservices architecture converted from a Spring Boot monolith. The system follows the Strangler Pattern for gradual migration and maintains behavioral equivalence with the original monolith.

## Architecture

### Infrastructure Services

1. **Eureka Server** (Port: 8761)
   - Service Registry and Discovery
   - Location: `eureka-server/`

2. **Config Server** (Port: 8888)
   - Centralized Configuration Management
   - Location: `config-server/`

3. **API Gateway** (Port: 8080)
   - Single entry point for all client requests
   - Load balancing and routing
   - Location: `api-gateway/`

### Business Microservices

1. **user-service** (Port: 8081)
   - User management and authentication
   - JWT token generation
   - Database: `user_db`
   - Location: `user-service/`

2. **payment-service** (Port: 8082)
   - Payment processing (Stripe integration)
   - Invoice generation
   - Database: `payment_db`
   - Location: `payment-service/`

3. **review-service** (Port: 8083)
   - Reviews and ratings for hotels
   - Database: `review_db`
   - Location: `review-service/`

4. **package-service** (Port: 8084)
   - Travel packages management
   - Hotels, Flights, Activities, Itineraries
   - Database: `package_db`
   - Location: `package-service/`

5. **booking-service** (Port: 8085)
   - Flight bookings
   - Hotel bookings
   - Package bookings
   - Database: `booking_db`
   - Location: `booking-service/`

## Technology Stack

- **Spring Boot**: 3.4.4
- **Spring Cloud**: 2024.0.0
- **Java**: 21
- **Maven**: Multi-module project
- **MySQL**: Database (one per service)
- **Eureka**: Service Discovery
- **Spring Cloud Gateway**: API Gateway
- **Spring Cloud Config**: Configuration Server
- **OpenFeign**: Inter-service communication
- **JWT**: Authentication

## Getting Started

### Prerequisites

- Java 21
- Maven 3.6+
- MySQL 8.0+
- Git

### Database Setup

Create the following databases in MySQL:

```sql
CREATE DATABASE user_db;
CREATE DATABASE payment_db;
CREATE DATABASE review_db;
CREATE DATABASE package_db;
CREATE DATABASE booking_db;
```

### Running the Services

**Start services in this order:**

1. **Eureka Server**
   ```bash
   cd eureka-server
   mvn spring-boot:run
   ```
   Access at: http://localhost:8761

2. **Config Server**
   ```bash
   cd config-server
   mvn spring-boot:run
   ```
   Access at: http://localhost:8888

3. **API Gateway**
   ```bash
   cd api-gateway
   mvn spring-boot:run
   ```
   Access at: http://localhost:8080

4. **Business Services** (can be started in any order)
   ```bash
   # User Service
   cd user-service
   mvn spring-boot:run

   # Payment Service
   cd payment-service
   mvn spring-boot:run

   # Review Service
   cd review-service
   mvn spring-boot:run

   # Package Service
   cd package-service
   mvn spring-boot:run

   # Booking Service
   cd booking-service
   mvn spring-boot:run
   ```

### Build All Services

From the root `microservices` directory:

```bash
mvn clean install
```

## API Gateway Routes

All requests should go through the API Gateway at `http://localhost:8080`:

- `/api/**` → user-service
- `/api/payments/**` → payment-service
- `/api/review/**` → review-service
- `/packages/**` → package-service
- `/flights/**` → package-service
- `/hotels/**` → package-service
- `/hotel-availability/**` → package-service
- `/itineraries/**` → package-service
- `/activities/**` → package-service
- `/flightBookings/**` → booking-service
- `/hotelBookings/**` → booking-service
- `/packageBookings/**` → booking-service

## Inter-Service Communication

Services communicate via **OpenFeign** clients:

- **payment-service** → user-service, booking-service
- **review-service** → user-service, package-service
- **package-service** → user-service
- **booking-service** → user-service, package-service, payment-service

## Database Per Service

Each microservice has its own database:

- **user_db**: Users table
- **payment_db**: Payment, Invoice tables
- **review_db**: Review table
- **package_db**: Package, Hotel, Flight, Activity, Itinerary, and related tables
- **booking_db**: FlightBooking, HotelBooking, PackageBooking tables

## Configuration

All services use Spring Cloud Config Server for centralized configuration. Configuration files are located in `config-server/src/main/resources/`.

## Service Discovery

All services register with Eureka Server. You can view registered services at:
http://localhost:8761

## Migration Strategy

This architecture follows the **Strangler Pattern**:

1. ✅ Infrastructure services created
2. ✅ payment-service extracted
3. ✅ review-service extracted
4. ✅ package-service extracted
5. ✅ booking-service extracted
6. ✅ user-service extracted

The monolith can now be gradually decommissioned as all functionality has been migrated to microservices.

## Notes

- All services are independently deployable
- No shared database access between services
- Inter-service calls use Feign clients
- All external calls go through API Gateway
- JWT authentication is handled by user-service
- Each service has its own exception handling

## Future Enhancements

- Add distributed tracing (Zipkin/Jaeger)
- Implement circuit breakers (Resilience4j)
- Add API documentation (Swagger/OpenAPI)
- Implement distributed caching (Redis)
- Add monitoring and metrics (Prometheus/Grafana)
- Implement event-driven architecture (Kafka/RabbitMQ)

