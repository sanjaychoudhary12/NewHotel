package com.Transylvania.Hotel.controller;

import com.Transylvania.Hotel.entity.Enums.PaymentMethod;
import com.Transylvania.Hotel.entity.Enums.PaymentStatus;
import com.Transylvania.Hotel.entity.Payment;
import com.Transylvania.Hotel.service.PaymentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payments")
@Tag(name = "Payments", description = "Manage hotel payments")
public class PaymentController {
    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @PostMapping("/initiate")
    @Operation(summary = "Initiate payment for a booking")
    public Payment initiatePayment(@RequestParam String bookingId,
                                   @RequestParam PaymentMethod method) {
        return service.initiatePayment(bookingId, method);
    }

    @PostMapping("/{paymentId}/process")
    @Operation(summary = "Process a payment")
    public Payment processPayment(@PathVariable String paymentId) {
        return service.processPayment(paymentId);
    }

    @PostMapping("/{paymentId}/refund")
    @Operation(summary = "Refund a payment")
    public Payment refundPayment(@PathVariable String paymentId) {
        return service.refundPayment(paymentId);
    }

    @GetMapping("/booking/{bookingId}")
    @Operation(summary = "Get payment by booking")
    public Payment getPaymentByBooking(@PathVariable String bookingId) {
        return service.getPaymentByBooking(bookingId);
    }

    @GetMapping
    @Operation(summary = "Get all payments")
    public List<Payment> getAllPayments() {
        return service.getAllPayments();
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Get payments by status")
    public List<Payment> getPaymentsByStatus(@PathVariable PaymentStatus status) {
        return service.getPaymentsByStatus(status);
    }
}

