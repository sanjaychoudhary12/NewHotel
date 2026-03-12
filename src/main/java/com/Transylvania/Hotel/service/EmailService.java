package com.Transylvania.Hotel.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private static final Logger log = LoggerFactory.getLogger(EmailService.class);

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Async
    public void sendEmail(String to, String subject, String body) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(body, true); // true = HTML
            mailSender.send(message);
            log.info("Email sent to={}, subject={}", to, subject);
        } catch (MessagingException e) {
            log.error("Failed to send email to={}, error={}", to, e.getMessage());
        }
    }

    // ─── Welcome Email ─────────────────────────────────
    @Async
    public void sendWelcomeEmail(String to, String name) {
        String subject = "Welcome to Hotel Transylvania! 🏨";
        String body = """
                <h2>Welcome, %s!</h2>
                <p>Thank you for registering at <b>Hotel Transylvania</b>.</p>
                <p>We are excited to have you with us.</p>
                <p>You can now browse our rooms and make bookings.</p>
                <br>
                <p>Best regards,<br><b>Hotel Transylvania Team</b></p>
                """.formatted(name);
        sendEmail(to, subject, body);
    }

    // ─── Booking Confirmation ──────────────────────────
    @Async
    public void sendBookingConfirmation(String to, String name,
                                        String roomNumber, String checkIn,
                                        String checkOut, double totalPrice) {
        String subject = "Booking Confirmed! 🎉";
        String body = """
                <h2>Booking Confirmed!</h2>
                <p>Dear <b>%s</b>,</p>
                <p>Your booking has been confirmed. Here are your details:</p>
                <table border="1" cellpadding="8" cellspacing="0">
                    <tr><td><b>Room Number</b></td><td>%s</td></tr>
                    <tr><td><b>Check-In</b></td><td>%s</td></tr>
                    <tr><td><b>Check-Out</b></td><td>%s</td></tr>
                    <tr><td><b>Total Price</b></td><td>₹%.2f</td></tr>
                </table>
                <br>
                <p>We look forward to welcoming you!</p>
                <p>Best regards,<br><b>Hotel Transylvania Team</b></p>
                """.formatted(name, roomNumber, checkIn, checkOut, totalPrice);
        sendEmail(to, subject, body);
    }

    // ─── Booking Cancellation ──────────────────────────
    @Async
    public void sendBookingCancellation(String to, String name,
                                        String roomNumber, String checkIn,
                                        String checkOut) {
        String subject = "Booking Cancelled ❌";
        String body = """
                <h2>Booking Cancelled</h2>
                <p>Dear <b>%s</b>,</p>
                <p>Your booking has been cancelled. Here are the details:</p>
                <table border="1" cellpadding="8" cellspacing="0">
                    <tr><td><b>Room Number</b></td><td>%s</td></tr>
                    <tr><td><b>Check-In</b></td><td>%s</td></tr>
                    <tr><td><b>Check-Out</b></td><td>%s</td></tr>
                </table>
                <br>
                <p>We hope to see you again soon!</p>
                <p>Best regards,<br><b>Hotel Transylvania Team</b></p>
                """.formatted(name, roomNumber, checkIn, checkOut);
        sendEmail(to, subject, body);
    }

    // ─── Payment Successful ────────────────────────────
    @Async
    public void sendPaymentSuccess(String to, String name,
                                   String paymentId, double amount,
                                   String method) {
        String subject = "Payment Successful! ✅";
        String body = """
                <h2>Payment Successful!</h2>
                <p>Dear <b>%s</b>,</p>
                <p>Your payment has been processed successfully.</p>
                <table border="1" cellpadding="8" cellspacing="0">
                    <tr><td><b>Payment ID</b></td><td>%s</td></tr>
                    <tr><td><b>Amount</b></td><td>₹%.2f</td></tr>
                    <tr><td><b>Method</b></td><td>%s</td></tr>
                </table>
                <br>
                <p>Thank you for your payment!</p>
                <p>Best regards,<br><b>Hotel Transylvania Team</b></p>
                """.formatted(name, paymentId, amount, method);
        sendEmail(to, subject, body);
    }

    // ─── Payment Refunded ──────────────────────────────
    @Async
    public void sendPaymentRefund(String to, String name,
                                  String paymentId, double amount) {
        String subject = "Payment Refunded 💰";
        String body = """
                <h2>Payment Refunded</h2>
                <p>Dear <b>%s</b>,</p>
                <p>Your payment has been refunded successfully.</p>
                <table border="1" cellpadding="8" cellspacing="0">
                    <tr><td><b>Payment ID</b></td><td>%s</td></tr>
                    <tr><td><b>Refund Amount</b></td><td>₹%.2f</td></tr>
                </table>
                <br>
                <p>Refund will reflect in 3-5 business days.</p>
                <p>Best regards,<br><b>Hotel Transylvania Team</b></p>
                """.formatted(name, paymentId, amount);
        sendEmail(to, subject, body);
    }
}

