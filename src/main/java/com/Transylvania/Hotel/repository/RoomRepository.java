package com.Transylvania.Hotel.repository;

import com.Transylvania.Hotel.entity.Enums.RoomStatus;
import com.Transylvania.Hotel.entity.Enums.RoomType;
import com.Transylvania.Hotel.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RoomRepository extends JpaRepository<Room, String> {

    List<Room> findByStatus(RoomStatus status);
    List<Room> findByType(RoomType type);
    List<Room> findByStatusAndType(RoomStatus status, RoomType type);
    boolean existsByRoomNumber(String roomNumber);
    long countByStatus(RoomStatus status);
}

