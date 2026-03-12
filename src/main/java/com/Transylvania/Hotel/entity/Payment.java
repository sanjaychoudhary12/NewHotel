package com.Transylvania.Hotel.entity;

import com.Transylvania.Hotel.entity.Enums.PaymentMethod;
import com.Transylvania.Hotel.entity.Enums.PaymentStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "payments")
public class Payment {
    @Id
    private String id;

    @OneToOne
    @JoinColumn(name = "booking_id", nullable = false)
    private Booking booking;

    @Column(nullable = false)
    private double amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentStatus status;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentMethod method;

    private LocalDateTime paidAt;
    private LocalDateTime createdAt;

    public Payment() {}

    public Payment(Booking booking, PaymentMethod method) {
        this.id = UUID.randomUUID().toString();
        this.booking = booking;
        this.amount = booking.getTotalPrice();
        this.method = method;
        this.status = PaymentStatus.PENDING;
        this.createdAt = LocalDateTime.now();
    }

    // Getters
    public String getId() { return id; }
    public Booking getBooking() { return booking; }
    public double getAmount() { return amount; }
    public PaymentStatus getStatus() { return status; }
    public PaymentMethod getMethod() { return method; }
    public LocalDateTime getPaidAt() { return paidAt; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    // Setters
    public void setStatus(PaymentStatus status) { this.status = status; }
    public void setPaidAt(LocalDateTime paidAt) { this.paidAt = paidAt; }

}
