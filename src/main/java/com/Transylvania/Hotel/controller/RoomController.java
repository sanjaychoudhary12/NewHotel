package com.Transylvania.Hotel.controller;

import com.Transylvania.Hotel.entity.Enums.RoomStatus;
import com.Transylvania.Hotel.entity.Enums.RoomType;
import com.Transylvania.Hotel.entity.Room;
import com.Transylvania.Hotel.service.RoomService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rooms")
@Tag(name = "Rooms", description = "Manage hotel rooms")
public class RoomController {

    private final RoomService service;

    public RoomController(RoomService service) {
        this.service = service;
    }

    @PostMapping
    @Operation(summary = "Add a new room")
    public Room createRoom(@RequestParam String roomNumber,
                           @RequestParam RoomType type,
                           @RequestParam double pricePerNight) {
        return service.createRoom(roomNumber, type, pricePerNight);
    }

    @GetMapping
    @Operation(summary = "Get all rooms")
    public List<Room> getAllRooms() {
        return service.getAllRooms();
    }

    @GetMapping("/available")
    @Operation(summary = "Get all available rooms")
    public List<Room> getAvailableRooms() {
        return service.getAvailableRooms();
    }

    @GetMapping("/type/{type}")
    @Operation(summary = "Get rooms by type")
    public List<Room> getRoomsByType(@PathVariable RoomType type) {
        return service.getRoomsByType(type);
    }

    @PutMapping("/{roomId}/status")
    @Operation(summary = "Update room status")
    public Room updateStatus(@PathVariable String roomId,
                             @RequestParam RoomStatus status) {
        return service.updateRoomStatus(roomId, status);
    }

    @PutMapping("/{roomId}/price")
    @Operation(summary = "Update room price")
    public Room updatePrice(@PathVariable String roomId,
                            @RequestParam double price) {
        return service.updateRoomPrice(roomId, price);
    }
}

