package com.Transylvania.Hotel.entity;

import com.Transylvania.Hotel.entity.Enums.RoomStatus;
import com.Transylvania.Hotel.entity.Enums.RoomType;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;


@Entity
@Table(name = "rooms")
public class Room {


        @Id
        private String id;

        @Column(nullable = false, unique = true)
        private String roomNumber;

        @Enumerated(EnumType.STRING)
        @Column(nullable = false)
        private RoomType type;           // SINGLE, DOUBLE, SUITE

        @Column(nullable = false)
        private double pricePerNight;

        @Enumerated(EnumType.STRING)
        @Column(nullable = false)
        private RoomStatus status;       // AVAILABLE, OCCUPIED, MAINTENANCE

        private LocalDateTime createdAt;

        public Room() {}

        public Room(String roomNumber, RoomType type, double pricePerNight) {
            this.id = UUID.randomUUID().toString();
            this.roomNumber = roomNumber;
            this.type = type;
            this.pricePerNight = pricePerNight;
            this.status = RoomStatus.AVAILABLE;
            this.createdAt = LocalDateTime.now();
        }

        // Getters
        public String getId() { return id; }
        public String getRoomNumber() { return roomNumber; }
        public RoomType getType() { return type; }
        public double getPricePerNight() { return pricePerNight; }
        public RoomStatus getStatus() { return status; }
        public LocalDateTime getCreatedAt() { return createdAt; }

        // Setters
        public void setStatus(RoomStatus status) { this.status = status; }
        public void setPricePerNight(double pricePerNight) { this.pricePerNight = pricePerNight; }
    }

