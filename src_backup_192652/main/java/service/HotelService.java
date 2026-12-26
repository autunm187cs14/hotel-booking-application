package com.example.HotelBookingApplication.service;

import com.example.hotelbookingapplication.entity.Hotel;
import com.example.hotelbookingapplication.exception.ResourceNotFoundException;
import com.example.hotelbookingapplication.repository.HotelRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class HotelService {
    private final HotelRepository repo;

    public HotelService(HotelRepository repo) { this.repo = repo; }

    public List<Hotel> getAll() { return repo.findAll(); }

    public Hotel getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found: " + id));
    }

    public Hotel create(Hotel hotel) {
        hotel.setId(null);
        return repo.save(hotel);
    }

    public Hotel update(Long id, Hotel hotel) {
        getById(id);
        hotel.setId(id);
        return repo.save(hotel);
    }

    public void delete(Long id) { repo.delete(getById(id)); }
}