package com.example.hotelbookingapplication.controller;

import com.example.hotelbookingapplication.entity.Room;
import com.example.hotelbookingapplication.exception.BadRequestException;
import com.example.hotelbookingapplication.repository.RoomRepository;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/search")
public class SearchController {

    private final RoomRepository roomRepository;

    public SearchController(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    @GetMapping("/rooms")
    public List<Room> available(
            @RequestParam(defaultValue = "") String location,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate checkIn,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate checkOut) {
        if (!checkOut.isAfter(checkIn))
            throw new BadRequestException("Check-out must be after check-in");
        return roomRepository.findAvailable(location, checkIn, checkOut);
    }
}