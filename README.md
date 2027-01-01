# Vehicle Rental Management System

A microservices backend for renting vehicles, built with Java 17 and Spring Boot. It covers users, vehicles, bookings, rentals, payments and notifications, with service discovery through Eureka and a Spring Cloud Gateway that checks JWTs.

> **Status:** work in progress. Kafka messaging and resilience patterns are not implemented yet.

## Architecture

```mermaid
flowchart LR
    C[Client] --> G[API Gateway :8080]
    G --> U[User :8081]
    G --> V[Vehicle :8082]
    G --> B[Booking :8083]
    G --> P[Payment :8084]
    G --> R[Rental :8085]
    G -.-> N[Notification :8086]
    B -->|OpenFeign| U
    B -->|OpenFeign| V
    B -->|RestClient| P
    R -->|RestClient| B
```

All services register with the Eureka server on port 8761. Calls between services use fixed `localhost` URLs.

| Module | Port | Database | Responsibility |
|---|---|---|---|
| `EurekaServerVehicle` | 8761 | - | Service registry |
| `ApigatewayVehicle` | 8080 | - | Routing and JWT validation |
| `UserService` | 8081 | `vehicle_user_db` | Users, roles, login |
| `VehicleService` | 8082 | `vehicledb` | Vehicle catalogue and status |
| `BookingService` | 8083 | `bookingdb` | Bookings, availability, pricing |
| `PaymentService` | 8084 | `paymentmgt` | Simulated payments and refunds |
| `RentalService` | 8085 | `rentalmgt` | Pickup and return |
| `NotificationService` | 8086 | `notificationmgt` | Notification records (no email is sent) |

## Tech stack

- Java 17, Spring Boot 4.2.1, Spring Cloud 2026.0.1
- Spring Web MVC, Spring Data JPA, MySQL
- Spring Cloud Gateway (WebFlux), Netflix Eureka, OpenFeign, RestClient
- Spring Security, JJWT 0.11.5
- springdoc OpenAPI, Lombok, Maven

## Getting started

### Prerequisites

- JDK 17 or later
- MySQL on `localhost:3306`

### 1. Clone

```bash
git clone https://github.com/Shraddha1128/Vehicle_Rental_Management_System.git
cd Vehicle_Rental_Management_System
```

### 2. Create the databases

```sql
CREATE DATABASE vehicle_user_db;
CREATE DATABASE vehicledb;
CREATE DATABASE bookingdb;
CREATE DATABASE paymentmgt;
CREATE DATABASE rentalmgt;
CREATE DATABASE notificationmgt;
```

### 3. Configure

In each service's `src/main/resources/application.properties`, set your MySQL username and password. Set the same Base64 `jwt.secret` (at least 32 bytes) in `UserService` and `ApigatewayVehicle`:

```bash
openssl rand -base64 32
```

### 4. Run

Start each module in its own terminal, in this order: Eureka, the six business services, then the gateway.

```bash
cd EurekaServerVehicle
./mvnw spring-boot:run      # Windows: mvnw.cmd spring-boot:run
```

Eureka dashboard: http://localhost:8761

Services that include springdoc serve Swagger UI at `http://localhost:<port>/swagger-ui.html` (User Service requires authentication for it).

### 5. Create the first user

Registration requires a token, so the first account must be inserted directly. Start `UserService` once so the tables exist, then run:

```sql
USE vehicle_user_db;
INSERT INTO role (role_name) VALUES ('ADMIN'), ('CUSTOMER');
INSERT INTO user (name, email, password, mobile, role_id)
VALUES ('Admin', 'admin@example.com', '{noop}admin123', '9999999999',
        (SELECT role_id FROM role WHERE role_name = 'ADMIN'));
```

`{noop}` stores the password as plain text. Use it for local testing only.

## JWT authentication

The system uses stateless JWT authentication, built with JJWT 0.11.5 and Spring Security.

```mermaid
sequenceDiagram
    participant C as Client
    participant G as API Gateway
    participant U as User Service
    C->>G: POST /api/users/login
    G->>U: Forward (no token needed)
    U-->>C: JWT and user details
    C->>G: Request with Bearer token
    G->>G: Validate signature and expiry
    G->>U: Forward to the target service
    U->>U: Validate token again
```

- **Issuing:** `UserService` checks the email and password, then signs a token with the shared `jwt.secret` (HMAC). The subject is the user's email, and the token expires after 1 hour.
- **Gateway check:** `JwtGlobalFilter` returns `401 Unauthorized` if a protected request has no valid Bearer token.
- **Service check:** `UserService` also validates the token with `JwtAuthenticationFilter`. Other services rely on the gateway when requests come through it.
- **Passwords:** stored using Spring's delegating password encoder (BCrypt by default).
- **Roles:** the login response includes the role name, but the token does not carry it.

Log in:

```bash
curl -X POST http://localhost:8080/api/users/login \
  -H "Content-Type: application/json" \
  -d '{"email":"admin@example.com","password":"admin123"}'
```

Response:

```json
{ "token": "<jwt>", "userId": 1, "name": "Admin",
  "email": "admin@example.com", "role": "ADMIN" }
```

Use the token:

```bash
curl http://localhost:8080/api/vehicles \
  -H "Authorization: Bearer <jwt>"
```

## API reference

All paths go through `http://localhost:8080`, except notifications (use port 8086).

### Users `/api/users`

| Method | Path | Description |
|---|---|---|
| POST | `/login` | Log in |
| POST | `/` | Register a user |
| GET | `/`, `/{id}`, `/email/{email}` | Read users |
| PUT / DELETE | `/{id}` | Update or delete |

```json
{ "name": "Asha", "email": "asha@example.com", "password": "secret123",
  "mobile": "9876543210", "role": { "roleName": "CUSTOMER" } }
```

### Vehicles `/api/vehicles`

| Method | Path | Description |
|---|---|---|
| POST / GET | `/` | Add or list vehicles |
| GET / PUT / DELETE | `/{id}` | Read, update or delete |
| GET | `/brand/{brand}`, `/category/{category}` | Filter |
| GET | `/fueltype/{fuelType}`, `/transmissionType/{type}` | Filter |
| GET | `/seatingcapacity/{n}`, `/Rent?minRent=&maxRent=` | Filter |
| GET | `/availablevehicle`, `/availablevehicle/{category}` | Available vehicles |
| GET | `/regiNum/{number}` | Find by registration number |
| GET | `/vehiclecount`, `/vehiclecount/{status}` | Counts |
| PUT | `/updatevehiclestatus/{id}?status=` | Change status |
| PUT | `/status?vehicleId=&status=` | Change status |

```json
{ "vehicleName": "City", "registrationNumber": "TS09AB1234", "brand": "Honda",
  "model": "ZX", "manufacturingYear": 2025, "fuelType": "PETROL",
  "transmissionType": "MANUAL", "category": "SEDAN",
  "seatingCapacity": 5, "rentPerDay": 2000 }
```

### Bookings `/api/bookings`

| Method | Path | Description |
|---|---|---|
| POST / GET | `/` | Create or list bookings |
| GET | `/{id}`, `/userid/{userId}`, `/vehicleId/{vehicleId}` | Read bookings |
| DELETE | `/{id}` | Cancel |
| PUT | `/updatestatus/{id}/status?status=` | Change status |
| PUT | `/updatebooking/{bookingId}` | Edit a booking |
| GET | `/check-availability?vehicleId=&startDate=&endDate=` | Check dates |
| GET | `/userbooking/{id}`, `/vehiclebooking/{id}` | User or vehicle of a booking |
| POST | `/makepayment` | Create a payment |
| PUT | `/processpayment/{paymentId}` | Process a payment |

```json
{ "userId": 1, "vehicleId": 1, "startDate": "2027-01-10", "endDate": "2027-01-12",
  "pickupLocation": "Hyderabad", "dropLocation": "Hyderabad",
  "bookingStatus": "PENDING" }
```

The total is `rentPerDay × (endDate − startDate)`. Send `bookingStatus`, because it has no default and the availability check only counts `PENDING` and `CONFIRMED` bookings.

### Payments `/api/payments`

| Method | Path | Description |
|---|---|---|
| POST / GET | `/` | Create or list payments |
| GET | `/{id}`, `/bookingId/{id}`, `/userId/{id}`, `/transactionId/{id}` | Read payments |
| PUT | `/updatestatus?paymentId=&status=` | Change status |
| PUT | `/processpayment/{id}` | `PENDING` to `SUCCESS` |
| PUT | `/refundpayment/{id}` | `SUCCESS` to `REFUNDED` |

```json
{ "bookingId": 1, "userId": 1, "amount": 4000, "paymentMethod": "UPI",
  "transactionId": "TXN001", "paymentStatus": "PENDING" }
```

### Rentals `/api/rentals`

| Method | Path | Description |
|---|---|---|
| POST | `/start` | Start a rental from a `CONFIRMED` booking |
| POST / GET | `/` | Create or list rentals |
| GET | `/{id}`, `/userId/{id}`, `/bookingId/{id}`, `/vehicleId/{id}` | Read rentals |
| PUT | `/startRental/{id}`, `/cancelRental/{id}` | Start or cancel |
| PUT | `/completeRental/{id}?actualReturnDateTime=` | Complete with a return time |
| PUT | `/return/{id}` | Return and mark the booking `COMPLETED` |

```json
{ "bookingId": 1, "pickupDateTime": "2027-01-10T10:00:00",
  "expectedReturnDateTime": "2027-01-12T10:00:00", "pickupLocation": "Hyderabad" }
```

### Notifications `/api/notifications` (port 8086)

| Method | Path | Description |
|---|---|---|
| POST / GET | `/` | Create or list |
| GET / DELETE | `/{id}` | Read or delete |
| GET | `/userId/{id}`, `/status/{status}`, `/type/{type}` | Filter |
| PUT | `/status/{id}?status=` | Change status |

## Allowed values

| Field | Values |
|---|---|
| Fuel type | `PETROL`, `DIESEL`, `CNG`, `ELECTRIC`, `HYBRID` |
| Transmission | `MANUAL`, `AUTOMATIC`, `AMT`, `CVT`, `DCT` |
| Category | `HATCHBACK`, `SEDAN`, `SUV`, `MUV`, `LUXURY`, `SPORTS`, `BIKE`, `SCOOTER` |
| Vehicle status | `AVAILABLE`, `BOOKED`, `MAINTENANCE`, `INACTIVE` |
| Booking status | `PENDING`, `CONFIRMED`, `CANCELLED`, `COMPLETED`, `REJECTED` |
| Rental status | `NOT_STARTED`, `ONGOING`, `COMPLETED`, `OVERDUE`, `CANCELLED` |
| Payment status | `PENDING`, `SUCCESS`, `FAILED`, `REFUNDED` |
| Payment method | `UPI`, `CREDIT_CARD`, `DEBIT_CARD`, `NET_BANKING`, `CASH` |

## Author

[Shraddha1128](https://github.com/Shraddha1128)
