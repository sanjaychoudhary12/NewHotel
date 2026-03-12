package com.Transylvania.Hotel.repository;

import com.Transylvania.Hotel.entity.Enums.PaymentStatus;
import com.Transylvania.Hotel.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, String> {
    Optional<Payment> findByBookingId(String bookingId);
    List<Payment> findByStatus(PaymentStatus status);
    boolean existsByBookingId(String bookingId);

    // ✅ new - total revenue from paid payments
    @Query("SELECT COALESCE(SUM(p.amount), 0) FROM Payment p WHERE p.status = 'PAID'")
    double getTotalRevenue();
}