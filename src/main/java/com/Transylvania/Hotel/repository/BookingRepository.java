package com.Transylvania.Hotel.repository;

import com.Transylvania.Hotel.entity.Booking;
import com.Transylvania.Hotel.entity.Enums.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, String> {

    List<Booking> findByUserId(String userId);
    List<Booking> findByRoomId(String roomId);
    List<Booking> findByStatus(BookingStatus status);
    long countByStatus(BookingStatus status);  // ✅ new

    // Check if room is already booked for given dates
    @Query("SELECT COUNT(b) > 0 FROM Booking b WHERE b.room.id = :roomId " +
            "AND b.status != 'CANCELLED' " +
            "AND b.checkInDate < :checkOut " +
            "AND b.checkOutDate > :checkIn")
    boolean isRoomBooked(@Param("roomId") String roomId,
                         @Param("checkIn") LocalDate checkIn,
                         @Param("checkOut") LocalDate checkOut);
}