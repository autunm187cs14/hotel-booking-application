
package com.example.hotelbookingapplication.controller;

import com.example.hotelbookingapplication.entity.Room;
import com.example.hotelbookingapplication.service.RoomService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    private final RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    // CREATE ROOM
    @PostMapping
    public ResponseEntity<Room> createRoom(
            @Valid @RequestBody Room room) {

        Room savedRoom = roomService.createRoom(room);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedRoom);
    }

    // GET ALL ROOMS
    @GetMapping
    public ResponseEntity<List<Room>> getAllRooms() {

        return ResponseEntity.ok(
                roomService.getAllRooms());
    }

    // GET ROOM BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Room> getRoomById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                roomService.getRoomById(id));
    }

    // GET ROOMS BY HOTEL ID
    @GetMapping("/hotel/{hotelId}")
    public ResponseEntity<List<Room>> getRoomsByHotelId(
            @PathVariable Long hotelId) {

        return ResponseEntity.ok(
                roomService.getRoomsByHotelId(hotelId));
    }

    // UPDATE ROOM
    @PutMapping("/{id}")
    public ResponseEntity<Room> updateRoom(
            @PathVariable Long id,
            @Valid @RequestBody Room room) {

        return ResponseEntity.ok(
                roomService.updateRoom(id, room));
    }

    // DELETE ROOM
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRoom(
            @PathVariable Long id) {

        roomService.deleteRoom(id);

        return ResponseEntity.noContent().build();
    }
}
