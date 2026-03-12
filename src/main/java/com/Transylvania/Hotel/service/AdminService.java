package com.Transylvania.Hotel.service;


import com.Transylvania.Hotel.dto.AdminStatsResponse;
import com.Transylvania.Hotel.entity.Booking;
import com.Transylvania.Hotel.entity.Enums.BookingStatus;
import com.Transylvania.Hotel.entity.Enums.PaymentStatus;
import com.Transylvania.Hotel.entity.Enums.RoomStatus;
import com.Transylvania.Hotel.entity.Enums.UserRole;
import com.Transylvania.Hotel.entity.Payment;
import com.Transylvania.Hotel.entity.Room;
import com.Transylvania.Hotel.entity.User;
import com.Transylvania.Hotel.repository.BookingRepository;
import com.Transylvania.Hotel.repository.PaymentRepository;
import com.Transylvania.Hotel.repository.RoomRepository;
import com.Transylvania.Hotel.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {
    private static final Logger log = LoggerFactory.getLogger(AdminService.class);

    private final UserRepository userRepository;
    private final RoomRepository roomRepository;
    private final BookingRepository bookingRepository;
    private final PaymentRepository paymentRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminService(UserRepository userRepository,
                        RoomRepository roomRepository,
                        BookingRepository bookingRepository,
                        PaymentRepository paymentRepository,
                        PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roomRepository = roomRepository;
        this.bookingRepository = bookingRepository;
        this.paymentRepository = paymentRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // ─── Dashboard Stats ───────────────────────────────

    public AdminStatsResponse getDashboardStats() {
        log.info("Fetching dashboard stats");
        return new AdminStatsResponse(
                userRepository.count(),
                roomRepository.count(),
                roomRepository.countByStatus(RoomStatus.AVAILABLE),
                roomRepository.countByStatus(RoomStatus.OCCUPIED),
                bookingRepository.count(),
                bookingRepository.countByStatus(BookingStatus.CONFIRMED),
                bookingRepository.countByStatus(BookingStatus.CANCELLED),
                bookingRepository.countByStatus(BookingStatus.COMPLETED),
                paymentRepository.count(),
                paymentRepository.getTotalRevenue()
        );
    }

    // ─── User Management ───────────────────────────────

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public List<User> getUsersByRole(UserRole role) {
        return userRepository.findByRole(role);
    }

    public User changeUserRole(String userId, UserRole role) {
        log.info("Changing role userId={}, role={}", userId, role);
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setRole(role);
        return userRepository.save(user);
    }

    public void deleteUser(String userId) {
        log.info("Admin deleting userId={}", userId);
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        userRepository.delete(user);
    }

    // ─── Room Management ───────────────────────────────

    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    public Room changeRoomStatus(String roomId, RoomStatus status) {
        log.info("Admin changing room status roomId={}, status={}", roomId, status);
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Room not found"));
        room.setStatus(status);
        return roomRepository.save(room);
    }

    // ─── Booking Management ────────────────────────────

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Booking confirmBooking(String bookingId) {
        log.info("Admin confirming bookingId={}", bookingId);
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        if (booking.getStatus() != BookingStatus.PENDING) {
            throw new RuntimeException("Only PENDING bookings can be confirmed");
        }
        booking.setStatus(BookingStatus.CONFIRMED);
        return bookingRepository.save(booking);
    }

    public Booking cancelBooking(String bookingId) {
        log.info("Admin cancelling bookingId={}", bookingId);
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        booking.setStatus(BookingStatus.CANCELLED);
        booking.getRoom().setStatus(RoomStatus.AVAILABLE);
        roomRepository.save(booking.getRoom());
        return bookingRepository.save(booking);
    }

    // ─── Payment Management ────────────────────────────

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    public Payment refundPayment(String paymentId) {
        log.info("Admin refunding paymentId={}", paymentId);
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
        if (payment.getStatus() != PaymentStatus.PAID) {
            throw new RuntimeException("Only PAID payments can be refunded");
        }
        payment.setStatus(PaymentStatus.REFUNDED);
        Booking booking = payment.getBooking();
        booking.setStatus(BookingStatus.CANCELLED);
        booking.getRoom().setStatus(RoomStatus.AVAILABLE);
        bookingRepository.save(booking);
        return paymentRepository.save(payment);
    }
}
