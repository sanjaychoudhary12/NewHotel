package com.Transylvania.Hotel.controller;

import com.Transylvania.Hotel.entity.Booking;
import com.Transylvania.Hotel.entity.Enums.BookingStatus;
import com.Transylvania.Hotel.service.BookingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/bookings")
@Tag(name = "Bookings", description = "Manage hotel bookings")
public class BookingController {


        private final BookingService service;

        public BookingController(BookingService service) {
            this.service = service;
        }

        @PostMapping
        @Operation(summary = "Create a new booking")
        public Booking createBooking(@RequestParam String userId,
                                     @RequestParam String roomId,
                                     @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate checkIn,
                                     @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate checkOut) {
            return service.createBooking(userId, roomId, checkIn, checkOut);
        }

        @GetMapping
        @Operation(summary = "Get all bookings")
        public List<Booking> getAllBookings() {
            return service.getAllBookings();
        }

        @GetMapping("/user/{userId}")
        @Operation(summary = "Get bookings by user")
        public List<Booking> getBookingsByUser(@PathVariable String userId) {
            return service.getBookingsByUser(userId);
        }

        @GetMapping("/status/{status}")
        @Operation(summary = "Get bookings by status")
        public List<Booking> getBookingsByStatus(@PathVariable BookingStatus status) {
            return service.getBookingsByStatus(status);
        }

        @PutMapping("/{bookingId}/status")
        @Operation(summary = "Update booking status")
        public Booking updateStatus(@PathVariable String bookingId,
                                    @RequestParam BookingStatus status) {
            return service.updateBookingStatus(bookingId, status);
        }

        @DeleteMapping("/{bookingId}/cancel")
        @Operation(summary = "Cancel a booking")
        public String cancelBooking(@PathVariable String bookingId) {
            service.cancelBooking(bookingId);
            return "Booking cancelled successfully";
        }
    }


//        **Your full project structure is now:**
//            ```
//    entity/
//            ├── User.java
// ├── Order.java
// ├── OrderStatus.java
// ├── Room.java
// ├── RoomType.java
// ├── RoomStatus.java
// ├── Booking.java        ✅ new
//            └── BookingStatus.java  ✅ new
//
//    repository/
//            ├── UserRepository.java
// ├── OrderRepository.java
// ├── RoomRepository.java
// └── BookingRepository.java  ✅ new
//
//    service/
//            ├── UserService.java
// ├── OrderService.java
// ├── RoomService.java
// └── BookingService.java     ✅ new
//
//    controller/
//            ├── UserController.java
// ├── OrderController.java
// ├── RoomController.java
// └── BookingController.java  ✅ new
//            ```
//
//            **Test flow in Postman or Swagger:**
//            ```
//            1. POST /users        → create a user, copy id
//2. POST /rooms        → create a room, copy id
//3. POST /bookings     → use userId, roomId, checkIn, checkOut
//4. GET  /bookings     → see your booking with totalPrice calculated
//5. PUT  /bookings/{id}/status?status=CONFIRMED
//6. DELETE /bookings/{id}/cancel → room goes back to AVAILABLE

