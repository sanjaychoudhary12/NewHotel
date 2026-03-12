package com.Transylvania.Hotel.service;

import com.Transylvania.Hotel.entity.Enums.OrderStatus;
import com.Transylvania.Hotel.entity.Order;
import com.Transylvania.Hotel.entity.User;
import com.Transylvania.Hotel.repository.OrderRepository;
import com.Transylvania.Hotel.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class OrderService {
    private static final Logger log = LoggerFactory.getLogger(OrderService.class);

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    public OrderService(OrderRepository orderRepository,
                        UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
    }

    public Order createOrder(String userId, double amount) {
        log.info("Creating order for userId={}, amount={}", userId, amount);
        User user = userRepository.findById(userId)
                .or(() -> userRepository.findByEmail(userId))
                .orElseThrow(() -> {
                    log.warn("User not found for userId={}", userId);
                    return new RuntimeException("User not found");
                });
        return orderRepository.save(new Order(user, amount));
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public List<Order> getOrdersByUser(String userId) {
        log.info("Fetching orders for userId={}", userId);
        return orderRepository.findByUserId(userId);
    }

    public List<Order> getOrdersByStatus(OrderStatus status) {
        return orderRepository.findByStatus(status);
    }

    public Order updateOrderStatus(String orderId, OrderStatus status) {
        log.info("Updating order status orderId={}, status={}", orderId, status);
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> {
                    log.warn("Order not found for orderId={}", orderId);
                    return new RuntimeException("Order not found");
                });
        order.setStatus(status);
        return orderRepository.save(order);
    }

    public void deleteOrder(String orderId) {
        log.info("Deleting order orderId={}", orderId);
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        orderRepository.delete(order);
    }
}

