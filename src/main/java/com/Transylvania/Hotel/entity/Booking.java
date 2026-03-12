package com.Transylvania.Hotel.entity;

import com.Transylvania.Hotel.entity.Enums.BookingStatus;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Entity
@Table(name = "bookings")
public class Booking {

        @Id
        private String id;

        @ManyToOne
        @JoinColumn(name = "user_id", nullable = false)
        private User user;

        @ManyToOne
        @JoinColumn(name = "room_id", nullable = false)
        private Room room;

        @Column(nullable = false)
        private LocalDate checkInDate;

        @Column(nullable = false)
        private LocalDate checkOutDate;

        @Column(nullable = false)
        private double totalPrice;

        @Enumerated(EnumType.STRING)
        @Column(nullable = false)
        private BookingStatus status;

        private LocalDateTime createdAt;

        public Booking() {}

        public Booking(User user, Room room, LocalDate checkInDate, LocalDate checkOutDate) {
            this.id = UUID.randomUUID().toString();
            this.user = user;
            this.room = room;
            this.checkInDate = checkInDate;
            this.checkOutDate = checkOutDate;
            this.totalPrice = calculateTotalPrice(room.getPricePerNight(), checkInDate, checkOutDate);
            this.status = BookingStatus.PENDING;
            this.createdAt = LocalDateTime.now();
        }

        private double calculateTotalPrice(double pricePerNight, LocalDate checkIn, LocalDate checkOut) {
            long nights = ChronoUnit.DAYS.between(checkIn, checkOut);
            return nights * pricePerNight;
        }

        // Getters
        public String getId() { return id; }
        public User getUser() { return user; }
        public Room getRoom() { return room; }
        public LocalDate getCheckInDate() { return checkInDate; }
        public LocalDate getCheckOutDate() { return checkOutDate; }
        public double getTotalPrice() { return totalPrice; }
        public BookingStatus getStatus() { return status; }
        public LocalDateTime getCreatedAt() { return createdAt; }

        // Setters
        public void setStatus(BookingStatus status) { this.status = status; }
    }

