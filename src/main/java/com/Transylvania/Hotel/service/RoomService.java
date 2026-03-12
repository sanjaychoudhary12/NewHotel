package com.Transylvania.Hotel.service;

import com.Transylvania.Hotel.entity.Enums.RoomStatus;
import com.Transylvania.Hotel.entity.Enums.RoomType;
import com.Transylvania.Hotel.entity.Room;
import com.Transylvania.Hotel.repository.RoomRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class RoomService {

    private static final Logger log = LoggerFactory.getLogger(RoomService.class);

    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public Room createRoom(String roomNumber, RoomType type, double pricePerNight) {
        if (roomRepository.existsByRoomNumber(roomNumber)) {
            log.warn("Room already exists with roomNumber={}", roomNumber);
            throw new RuntimeException("Room number already exists");
        }
        log.info("Creating room roomNumber={}, type={}, price={}", roomNumber, type, pricePerNight);
        return roomRepository.save(new Room(roomNumber, type, pricePerNight));
    }

    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    public List<Room> getAvailableRooms() {
        return roomRepository.findByStatus(RoomStatus.AVAILABLE);
    }

    public List<Room> getRoomsByType(RoomType type) {
        return roomRepository.findByType(type);
    }

    public Room updateRoomStatus(String roomId, RoomStatus status) {
        log.info("Updating room status roomId={}, status={}", roomId, status);
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> {
                    log.warn("Room not found for roomId={}", roomId);
                    return new RuntimeException("Room not found");
                });
        room.setStatus(status);
        return roomRepository.save(room);
    }

    public Room updateRoomPrice(String roomId, double newPrice) {
        log.info("Updating room price roomId={}, newPrice={}", roomId, newPrice);
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Room not found"));
        room.setPricePerNight(newPrice);
        return roomRepository.save(room);
    }
}

