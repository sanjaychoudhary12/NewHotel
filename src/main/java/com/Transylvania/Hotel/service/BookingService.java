package com.Transylvania.Hotel.service;

import com.Transylvania.Hotel.entity.*;
import com.Transylvania.Hotel.entity.Enums.BookingStatus;
import com.Transylvania.Hotel.entity.Enums.RoomStatus;
import com.Transylvania.Hotel.repository.BookingRepository;
import com.Transylvania.Hotel.repository.RoomRepository;
import com.Transylvania.Hotel.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class BookingService {

    private static final Logger log = LoggerFactory.getLogger(BookingService.class);

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final RoomRepository roomRepository;
    private final EmailService emailService;

    public BookingService(BookingRepository bookingRepository,
                          UserRepository userRepository,
                          RoomRepository roomRepository,
                          EmailService emailService) {
        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
        this.roomRepository = roomRepository;
        this.emailService = emailService;
    }

    public Booking createBooking(String userId, String roomId,
                                 LocalDate checkIn, LocalDate checkOut) {
        log.info("Creating booking userId={}, roomId={}, checkIn={}, checkOut={}",
                userId, roomId, checkIn, checkOut);

        if (!checkOut.isAfter(checkIn)) {
            throw new RuntimeException("Check-out date must be after check-in date");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> {
                    log.warn("User not found userId={}", userId);
                    return new RuntimeException("User not found");
                });

        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> {
                    log.warn("Room not found roomId={}", roomId);
                    return new RuntimeException("Room not found");
                });

        if (bookingRepository.isRoomBooked(roomId, checkIn, checkOut)) {
            log.warn("Room not available roomId={}", roomId);
            throw new RuntimeException("Room is not available for selected dates");
        }

        if (room.getStatus() == RoomStatus.MAINTENANCE) {
            throw new RuntimeException("Room is under maintenance");
        }

        Booking booking = new Booking(user, room, checkIn, checkOut);
        room.setStatus(RoomStatus.OCCUPIED);
        roomRepository.save(room);

        // FIX 1: Save booking first, then send email
        Booking savedBooking = bookingRepository.save(booking);

        emailService.sendBookingConfirmation(
                user.getEmail(),
                user.getName(),
                room.getRoomNumber(),
                checkIn.toString(),
                checkOut.toString(),
                savedBooking.getTotalPrice()
        );

        log.info("Booking created successfully id={}, totalPrice={}",
                savedBooking.getId(), savedBooking.getTotalPrice());
        return savedBooking;
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public List<Booking> getBookingsByUser(String userId) {
        log.info("Fetching bookings for userId={}", userId);
        return bookingRepository.findByUserId(userId);
    }

    public List<Booking> getBookingsByStatus(BookingStatus status) {
        return bookingRepository.findByStatus(status);
    }

    public Booking updateBookingStatus(String bookingId, BookingStatus status) {
        log.info("Updating booking status bookingId={}, status={}", bookingId, status);
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        booking.setStatus(status);

        // FIX 2: Send cancellation email only for CANCELLED status
        if (status == BookingStatus.CANCELLED) {
            emailService.sendBookingCancellation(
                    booking.getUser().getEmail(),
                    booking.getUser().getName(),
                    booking.getRoom().getRoomNumber(),
                    booking.getCheckInDate().toString(),
                    booking.getCheckOutDate().toString()
            );
        }

        // FIX 3: Free room for both CANCELLED and COMPLETED (was trapped inside
        //         the CANCELLED-only block, so COMPLETED never freed the room)
        if (status == BookingStatus.CANCELLED || status == BookingStatus.COMPLETED) {
            Room room = booking.getRoom();
            room.setStatus(RoomStatus.AVAILABLE);
            roomRepository.save(room);
            log.info("Room freed up roomId={}", room.getId());
        }

        // FIX 4: Save is now always called, not only in the CANCELLED branch
        return bookingRepository.save(booking);
    }

    // FIX 5: cancelBooking is now a proper top-level method, not nested inside
    //         updateBookingStatus's if-block
    public void cancelBooking(String bookingId) {
        log.info("Cancelling booking bookingId={}", bookingId);
        updateBookingStatus(bookingId, BookingStatus.CANCELLED);
    }
}