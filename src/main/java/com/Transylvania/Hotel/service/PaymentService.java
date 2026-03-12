package com.Transylvania.Hotel.service;

import com.Transylvania.Hotel.entity.Booking;
import com.Transylvania.Hotel.entity.Enums.BookingStatus;
import com.Transylvania.Hotel.entity.Enums.PaymentMethod;
import com.Transylvania.Hotel.entity.Enums.PaymentStatus;
import com.Transylvania.Hotel.entity.Enums.RoomStatus;
import com.Transylvania.Hotel.entity.Payment;
import com.Transylvania.Hotel.repository.BookingRepository;
import com.Transylvania.Hotel.repository.PaymentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PaymentService {
    private static final Logger log = LoggerFactory.getLogger(PaymentService.class);

    private final PaymentRepository paymentRepository;
    private final BookingRepository bookingRepository;
    private final EmailService emailService;

    public PaymentService(PaymentRepository paymentRepository,
                          BookingRepository bookingRepository,
                          EmailService emailService) {
        this.paymentRepository = paymentRepository;
        this.bookingRepository = bookingRepository;
        this.emailService = emailService;
    }

    public Payment initiatePayment(String bookingId, PaymentMethod method) {
        log.info("Initiating payment bookingId={}, method={}", bookingId, method);

        // Check booking exists
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> {
                    log.warn("Booking not found bookingId={}", bookingId);
                    return new RuntimeException("Booking not found");
                });

        // Check booking is confirmed
        if (booking.getStatus() != BookingStatus.CONFIRMED) {
            throw new RuntimeException("Booking must be CONFIRMED before payment");
        }

        // Check payment already exists
        if (paymentRepository.existsByBookingId(bookingId)) {
            throw new RuntimeException("Payment already exists for this booking");
        }

        Payment payment = new Payment(booking, method);
        return paymentRepository.save(payment);
    }

    public Payment processPayment(String paymentId) {
        log.info("Processing payment paymentId={}", paymentId);

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        if (payment.getStatus() == PaymentStatus.PAID) {
            throw new RuntimeException("Payment already processed");
        }

        // Simulate payment processing
        payment.setStatus(PaymentStatus.PAID);
        payment.setPaidAt(LocalDateTime.now());

        // Update booking to COMPLETED
        Booking booking = payment.getBooking();
        booking.setStatus(BookingStatus.COMPLETED);
        bookingRepository.save(booking);

        // In processPayment() — add after saving:
        emailService.sendPaymentSuccess(
                payment.getBooking().getUser().getEmail(),
                payment.getBooking().getUser().getName(),
                payment.getId(),
                payment.getAmount(),
                payment.getMethod().name()
        );


        log.info("Payment successful paymentId={}, amount={}", paymentId, payment.getAmount());
        return paymentRepository.save(payment);
    }

    public Payment refundPayment(String paymentId) {
        log.info("Refunding payment paymentId={}", paymentId);

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        if (payment.getStatus() != PaymentStatus.PAID) {
            throw new RuntimeException("Only PAID payments can be refunded");
        }

        payment.setStatus(PaymentStatus.REFUNDED);

        // Cancel the booking and free up room
        Booking booking = payment.getBooking();
        booking.setStatus(BookingStatus.CANCELLED);
        booking.getRoom().setStatus(RoomStatus.AVAILABLE);
        bookingRepository.save(booking);

        // In refundPayment() — add after saving:
        emailService.sendPaymentRefund(
                payment.getBooking().getUser().getEmail(),
                payment.getBooking().getUser().getName(),
                payment.getId(),
                payment.getAmount()
        );

        log.info("Payment refunded paymentId={}", paymentId);
        return paymentRepository.save(payment);
    }

    public Payment getPaymentByBooking(String bookingId) {
        return paymentRepository.findByBookingId(bookingId)
                .orElseThrow(() -> new RuntimeException("Payment not found for booking"));
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    public List<Payment> getPaymentsByStatus(PaymentStatus status) {
        return paymentRepository.findByStatus(status);
    }
}

