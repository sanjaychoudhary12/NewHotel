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

        public BookingService(BookingRepository bookingRepository,
                              UserRepository userRepository,
                              RoomRepository roomRepository) {
            this.bookingRepository = bookingRepository;
            this.userRepository = userRepository;
            this.roomRepository = roomRepository;
        }

        public Booking createBooking(String userId, String roomId,
                                     LocalDate checkIn, LocalDate checkOut) {
            log.info("Creating booking userId={}, roomId={}, checkIn={}, checkOut={}",
                    userId, roomId, checkIn, checkOut);

            // Validate dates
            if (!checkOut.isAfter(checkIn)) {
                throw new RuntimeException("Check-out date must be after check-in date");
            }

            // Find user
            User user = userRepository.findById(userId)
                    .orElseThrow(() -> {
                        log.warn("User not found userId={}", userId);
                        return new RuntimeException("User not found");
                    });

            // Find room
            Room room = roomRepository.findById(roomId)
                    .orElseThrow(() -> {
                        log.warn("Room not found roomId={}", roomId);
                        return new RuntimeException("Room not found");
                    });

            // Check room availability
            if (bookingRepository.isRoomBooked(roomId, checkIn, checkOut)) {
                log.warn("Room not available roomId={}", roomId);
                throw new RuntimeException("Room is not available for selected dates");
            }

            // Check room status
            if (room.getStatus() == RoomStatus.MAINTENANCE) {
                throw new RuntimeException("Room is under maintenance");
            }

            // Create booking and update room status
            Booking booking = new Booking(user, room, checkIn, checkOut);
            room.setStatus(RoomStatus.OCCUPIED);
            roomRepository.save(room);

            log.info("Booking created successfully id={}, totalPrice={}",
                    booking.getId(), booking.getTotalPrice());
            return bookingRepository.save(booking);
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

            // Free up room if booking is cancelled or completed
            if (status == BookingStatus.CANCELLED || status == BookingStatus.COMPLETED) {
                Room room = booking.getRoom();
                room.setStatus(RoomStatus.AVAILABLE);
                roomRepository.save(room);
                log.info("Room freed up roomId={}", room.getId());
            }

            return bookingRepository.save(booking);
        }

        public void cancelBooking(String bookingId) {
            log.info("Cancelling booking bookingId={}", bookingId);
            updateBookingStatus(bookingId, BookingStatus.CANCELLED);
        }
    }

