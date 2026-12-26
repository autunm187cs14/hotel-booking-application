
package com.example.hotelbookingapplication.service;

import com.example.hotelbookingapplication.entity.Hotel;
import com.example.hotelbookingapplication.repository.HotelRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HotelService {

    private final HotelRepository hotelRepository;

    public HotelService(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    // Get all hotels
    public List<Hotel> getAllHotels() {
        return hotelRepository.findAll();
    }

    // Get hotel by ID
    public Hotel getHotelById(Long id) {
        return hotelRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Hotel not found with ID: " + id));
    }

    // Add hotel
    public Hotel addHotel(Hotel hotel) {
        hotel.setId(null);
        return hotelRepository.save(hotel);
    }

    // Update hotel
    public Hotel updateHotel(Long id, Hotel updatedHotel) {

        Hotel existingHotel = getHotelById(id);

        existingHotel.setName(updatedHotel.getName());
        existingHotel.setLocation(updatedHotel.getLocation());
        existingHotel.setDescription(updatedHotel.getDescription());
        existingHotel.setRating(updatedHotel.getRating());

        return hotelRepository.save(existingHotel);
    }

    // Delete hotel
    public void deleteHotel(Long id) {
        Hotel hotel = getHotelById(id);
        hotelRepository.delete(hotel);
    }
}
