package com.Transylvania.Hotel.controller;

import com.Transylvania.Hotel.dto.AdminStatsResponse;
import com.Transylvania.Hotel.entity.Booking;
import com.Transylvania.Hotel.entity.Enums.RoomStatus;
import com.Transylvania.Hotel.entity.Enums.UserRole;
import com.Transylvania.Hotel.entity.Payment;
import com.Transylvania.Hotel.entity.Room;
import com.Transylvania.Hotel.entity.User;
import com.Transylvania.Hotel.service.AdminService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@Tag(name = "Admin", description = "Admin management features")
public class AdminController {
    private final AdminService service;

    public AdminController(AdminService service) {
        this.service = service;
    }

    // ─── Dashboard ─────────────────────────────────────

    @GetMapping("/dashboard")
    @Operation(summary = "Get dashboard stats")
    public AdminStatsResponse getDashboard() {
        return service.getDashboardStats();
    }

    // ─── User Management ───────────────────────────────

    @GetMapping("/users")
    @Operation(summary = "Get all users")
    public List<User> getAllUsers() {
        return service.getAllUsers();
    }

    @GetMapping("/users/role/{role}")
    @Operation(summary = "Get users by role")
    public List<User> getUsersByRole(@PathVariable UserRole role) {
        return service.getUsersByRole(role);
    }

    @PutMapping("/users/{userId}/role")
    @Operation(summary = "Change user role")
    public User changeUserRole(@PathVariable String userId,
                               @RequestParam UserRole role) {
        return service.changeUserRole(userId, role);
    }

    @DeleteMapping("/users/{userId}")
    @Operation(summary = "Delete user")
    public String deleteUser(@PathVariable String userId) {
        service.deleteUser(userId);
        return "User deleted successfully";
    }

    // ─── Room Management ───────────────────────────────

    @GetMapping("/rooms")
    @Operation(summary = "Get all rooms")
    public List<Room> getAllRooms() {
        return service.getAllRooms();
    }

    @PutMapping("/rooms/{roomId}/status")
    @Operation(summary = "Change room status")
    public Room changeRoomStatus(@PathVariable String roomId,
                                 @RequestParam RoomStatus status) {
        return service.changeRoomStatus(roomId, status);
    }

    // ─── Booking Management ────────────────────────────

    @GetMapping("/bookings")
    @Operation(summary = "Get all bookings")
    public List<Booking> getAllBookings() {
        return service.getAllBookings();
    }

    @PutMapping("/bookings/{bookingId}/confirm")
    @Operation(summary = "Confirm a booking")
    public Booking confirmBooking(@PathVariable String bookingId) {
        return service.confirmBooking(bookingId);
    }

    @PutMapping("/bookings/{bookingId}/cancel")
    @Operation(summary = "Cancel a booking")
    public Booking cancelBooking(@PathVariable String bookingId) {
        return service.cancelBooking(bookingId);
    }

    // ─── Payment Management ────────────────────────────

    @GetMapping("/payments")
    @Operation(summary = "Get all payments")
    public List<Payment> getAllPayments() {
        return service.getAllPayments();
    }

    @PostMapping("/payments/{paymentId}/refund")
    @Operation(summary = "Refund a payment")
    public Payment refundPayment(@PathVariable String paymentId) {
        return service.refundPayment(paymentId);
    }

}
