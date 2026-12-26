
package com.example.hotelbookingapplication.controller;

import com.example.hotelbookingapplication.entity.Hotel;
import com.example.hotelbookingapplication.service.HotelService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hotels")
public class HotelController {

    private final HotelService hotelService;

    public HotelController(HotelService hotelService) {
        this.hotelService = hotelService;
    }

    // GET all hotels
    @GetMapping
    public List<Hotel> getAllHotels() {
        return hotelService.getAllHotels();
    }

    // GET hotel by ID
    @GetMapping("/{id}")
    public Hotel getHotelById(@PathVariable Long id) {
        return hotelService.getHotelById(id);
    }

    // POST new hotel
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Hotel addHotel(@Valid @RequestBody Hotel hotel) {
        return hotelService.addHotel(hotel);
    }

    // PUT update hotel
    @PutMapping("/{id}")
    public Hotel updateHotel(
            @PathVariable Long id,
            @Valid @RequestBody Hotel hotel) {

        return hotelService.updateHotel(id, hotel);
    }

    // DELETE hotel
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteHotel(@PathVariable Long id) {
        hotelService.deleteHotel(id);
    }
}
