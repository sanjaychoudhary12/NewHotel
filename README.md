# 🏨 Hotel Transylvania — Room Booking System

A full-featured Hotel Room Booking REST API built with Spring Boot 4.0.3 and MySQL.

---

## 🚀 Tech Stack

| Technology | Version |
|---|---|
| Java | 17 |
| Spring Boot | 4.0.3 |
| Spring Security | 7.0.3 |
| Spring Data JPA | 4.0.3 |
| Hibernate | 7.2.4 |
| MySQL | 8.0 |
| JWT (jjwt) | 0.12.6 |
| Springdoc OpenAPI | 3.0.2 |
| Spring Mail | 4.0.3 |
| Maven | 3.x |

---

## 📁 Project Structure

```
src/main/java/com/Transylvania/Hotel/
├── config/
│   ├── SecurityConfig.java       # JWT security configuration
│   └── SwaggerConfig.java        # OpenAPI/Swagger configuration
├── controller/
│   ├── AuthController.java       # Register & login
│   ├── UserController.java       # User CRUD
│   ├── RoomController.java       # Room management
│   ├── BookingController.java    # Booking management
│   ├── PaymentController.java    # Payment processing
│   ├── OrderController.java      # Order management
│   └── AdminController.java      # Admin features
├── dto/
│   ├── AuthRequest.java          # Login request body
│   ├── AuthResponse.java         # JWT token response
│   └── AdminStatsResponse.java   # Dashboard stats
├── entity/
│   ├── User.java / UserRole.java
│   ├── Room.java / RoomType.java / RoomStatus.java
│   ├── Booking.java / BookingStatus.java
│   ├── Payment.java / PaymentStatus.java / PaymentMethod.java
│   └── Order.java / OrderStatus.java
├── repository/
│   ├── UserRepository.java
│   ├── RoomRepository.java
│   ├── BookingRepository.java
│   ├── PaymentRepository.java
│   └── OrderRepository.java
├── security/
│   ├── JwtUtil.java              # JWT token generation & validation
│   └── JwtFilter.java            # JWT request filter
└── service/
    ├── AuthService.java
    ├── UserService.java
    ├── RoomService.java
    ├── BookingService.java
    ├── PaymentService.java
    ├── OrderService.java
    ├── AdminService.java
    └── EmailService.java
```

---

## ⚙️ Setup & Installation

### Prerequisites
- Java 17
- MySQL 8.0
- Maven 3.x
- Gmail account with App Password (for email notifications)

### 1. Clone the project
```bash
git clone https://github.com/yourusername/hotel.git
cd hotel
```

### 2. Create MySQL database
```sql
CREATE DATABASE hotelsdb;
```

### 3. Configure `application.properties`
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/hotelsdb
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.mail.username=your-email@gmail.com
spring.mail.password=your-app-password
```

### 4. Run the application
```bash
mvn spring-boot:run
```

---

## 🔗 Useful URLs

| URL | Description |
|---|---|
| `http://localhost:8080/swagger-ui/index.html` | Swagger API docs |
| `http://localhost:8080/api-docs` | Raw OpenAPI JSON |
| `http://localhost:8080/actuator/health` | App health |
| `http://localhost:8080/actuator/logfile` | Live logs |
| `http://localhost:8080/actuator/metrics` | App metrics |

---

## 🔐 Authentication

This API uses **JWT Bearer Token** authentication.

### Register
```
POST /auth/register?name=John&email=john@gmail.com&username=john&password=1234
```

### Login
```
POST /auth/login
Body: { "username": "john", "password": "1234" }
```

### Use token
```
Authorization: Bearer <your-token>
```

### User Roles
| Role | Access |
|---|---|
| `GUEST` | Rooms, Bookings, Payments |
| `ADMIN` | Everything including /admin/** |

---

## 📋 API Endpoints

### 🔓 Auth (Public)
| Method | Endpoint | Description |
|---|---|---|
| POST | `/auth/register` | Register new user |
| POST | `/auth/login` | Login & get token |

### 👤 Users (ADMIN only)
| Method | Endpoint | Description |
|---|---|---|
| POST | `/users` | Create user |
| GET | `/users` | Get all users |
| GET | `/users/{id}` | Get user by ID |
| GET | `/users/email/{email}` | Get user by email |
| PUT | `/users/{id}` | Update user |
| DELETE | `/users/{id}` | Delete user |

### 🏠 Rooms (Authenticated)
| Method | Endpoint | Description |
|---|---|---|
| POST | `/rooms` | Add a room |
| GET | `/rooms` | Get all rooms |
| GET | `/rooms/available` | Get available rooms |
| GET | `/rooms/type/{type}` | Get rooms by type |
| PUT | `/rooms/{id}/status` | Update room status |
| PUT | `/rooms/{id}/price` | Update room price |

### 📅 Bookings (Authenticated)
| Method | Endpoint | Description |
|---|---|---|
| POST | `/bookings` | Create booking |
| GET | `/bookings` | Get all bookings |
| GET | `/bookings/user/{userId}` | Get bookings by user |
| GET | `/bookings/status/{status}` | Get bookings by status |
| PUT | `/bookings/{id}/status` | Update booking status |
| DELETE | `/bookings/{id}/cancel` | Cancel booking |

### 💳 Payments (Authenticated)
| Method | Endpoint | Description |
|---|---|---|
| POST | `/payments/initiate` | Initiate payment |
| POST | `/payments/{id}/process` | Process payment |
| POST | `/payments/{id}/refund` | Refund payment |
| GET | `/payments` | Get all payments |
| GET | `/payments/booking/{bookingId}` | Get payment by booking |
| GET | `/payments/status/{status}` | Get payments by status |

### 👑 Admin (ADMIN only)
| Method | Endpoint | Description |
|---|---|---|
| GET | `/admin/dashboard` | Dashboard stats |
| GET | `/admin/users` | Get all users |
| PUT | `/admin/users/{id}/role` | Change user role |
| DELETE | `/admin/users/{id}` | Delete user |
| GET | `/admin/rooms` | Get all rooms |
| PUT | `/admin/rooms/{id}/status` | Change room status |
| GET | `/admin/bookings` | Get all bookings |
| PUT | `/admin/bookings/{id}/confirm` | Confirm booking |
| PUT | `/admin/bookings/{id}/cancel` | Cancel booking |
| GET | `/admin/payments` | Get all payments |
| POST | `/admin/payments/{id}/refund` | Refund payment |

---

## 🔄 Booking Flow

```
1. Register/Login          → get JWT token
2. POST /rooms             → create room (admin)
3. POST /bookings          → create booking (PENDING)
4. PUT /admin/bookings/confirm → confirm booking (CONFIRMED)
5. POST /payments/initiate → initiate payment
6. POST /payments/process  → process payment (PAID)
7. POST /payments/refund   → refund if needed (REFUNDED)
```

---

## 📧 Email Notifications

Automatic emails are sent for:
- ✅ Welcome on registration
- ✅ Booking confirmation
- ✅ Booking cancellation
- ✅ Payment successful
- ✅ Payment refunded

---

## 📊 Monitoring

| Endpoint | Description |
|---|---|
| `/actuator/health` | App health status |
| `/actuator/logfile` | View log file |
| `/actuator/metrics` | App metrics |
| `/actuator/loggers` | Logger levels |
| `/actuator/info` | App info |

---

## 🗄️ Database Schema

```
users
 ├── id (PK)
 ├── name, email, username, password
 ├── role (ADMIN/GUEST)
 └── created_at

rooms
 ├── id (PK)
 ├── room_number, type, price_per_night
 ├── status (AVAILABLE/OCCUPIED/MAINTENANCE)
 └── created_at

bookings
 ├── id (PK)
 ├── user_id (FK → users)
 ├── room_id (FK → rooms)
 ├── check_in_date, check_out_date
 ├── total_price
 ├── status (PENDING/CONFIRMED/CANCELLED/COMPLETED)
 └── created_at

payments
 ├── id (PK)
 ├── booking_id (FK → bookings)
 ├── amount, method (CASH/CARD)
 ├── status (PENDING/PAID/FAILED/REFUNDED)
 ├── paid_at
 └── created_at
```

---

## 🔜 Roadmap

- [ ] Reviews & Ratings
- [ ] Room image uploads
- [ ] Discount / coupon codes
- [ ] Microservices migration

---

## 👨‍💻 Author

**Sanjay**
Hotel Transylvania Project — 2026