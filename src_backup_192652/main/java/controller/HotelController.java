package com.example.HotelBookingApplication.controller;

import com.example.hotelbookingapplication.entity.Hotel;
import com.example.hotelbookingapplication.service.HotelService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/hotels")
public class HotelController {
    private final HotelService service;

    public HotelController(HotelService service) { this.service = service; }

    @GetMapping
    public List<Hotel> getAll() { return service.getAll(); }

    @GetMapping("/{id}")
    public Hotel getById(@PathVariable Long id) { return service.getById(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Hotel create(@Valid @RequestBody Hotel hotel) { return service.create(hotel); }

    @PutMapping("/{id}")
    public Hotel update(@PathVariable Long id, @Valid @RequestBody Hotel hotel) {
        return service.update(id, hotel);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}