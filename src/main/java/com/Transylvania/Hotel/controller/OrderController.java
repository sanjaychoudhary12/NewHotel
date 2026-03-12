package com.Transylvania.Hotel.controller;


import com.Transylvania.Hotel.entity.Enums.OrderStatus;
import com.Transylvania.Hotel.entity.Order;
import com.Transylvania.Hotel.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@Tag(name = "Orders", description = "Manage hotel orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    @Operation(summary = "Create a new order")
    public Order createOrder(@RequestParam String userId,
                             @RequestParam double amount) {
        return service.createOrder(userId, amount);
    }

    @GetMapping
    @Operation(summary = "Get all orders")
    public List<Order> getAllOrders() {
        return service.getAllOrders();
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Get orders by user")
    public List<Order> getOrdersByUser(@PathVariable String userId) {
        return service.getOrdersByUser(userId);
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Get orders by status")
    public List<Order> getOrdersByStatus(@PathVariable OrderStatus status) {
        return service.getOrdersByStatus(status);
    }

    @PutMapping("/{orderId}/status")
    @Operation(summary = "Update order status")
    public Order updateStatus(@PathVariable String orderId,
                              @RequestParam OrderStatus status) {
        return service.updateOrderStatus(orderId, status);
    }

    @DeleteMapping("/{orderId}")
    @Operation(summary = "Delete order")
    public String deleteOrder(@PathVariable String orderId) {
        service.deleteOrder(orderId);
        return "Order deleted successfully";
    }
}

