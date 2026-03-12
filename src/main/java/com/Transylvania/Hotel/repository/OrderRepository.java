package com.Transylvania.Hotel.repository;

import com.Transylvania.Hotel.entity.Enums.OrderStatus;
import com.Transylvania.Hotel.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, String> {
    List<Order> findByUserId(String userId);
    List<Order> findByStatus(OrderStatus status);
    List<Order> findByUserIdAndStatus(String userId, OrderStatus status);
}