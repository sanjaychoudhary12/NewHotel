package com.Transylvania.Hotel.entity;

import com.Transylvania.Hotel.entity.Enums.OrderStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "orders")
public class Order {
    @Id
    private String id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private double amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status;

    private LocalDateTime createdAt;

    public Order() {}

    public Order(User user, double amount) {
        this.id = UUID.randomUUID().toString();
        this.user = user;
        this.amount = amount;
        this.status = OrderStatus.PENDING;
        this.createdAt = LocalDateTime.now();
    }

    // Getters
    public String getId() { return id; }
    public User getUser() { return user; }
    public double getAmount() { return amount; }
    public OrderStatus getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    // Setters
    public void setStatus(OrderStatus status) { this.status = status; }
    public void setAmount(double amount) { this.amount = amount; }
}

