package com.example.hotelbookingapplication.controller;

import com.example.hotelbookingapplication.dto.BookingRequest;
import com.example.hotelbookingapplication.dto.BookingResponse;
import com.example.hotelbookingapplication.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    public ResponseEntity<BookingResponse> create(@Valid @RequestBody BookingRequest req,
                                                  Authentication auth) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(bookingService.create(auth.getName(), req));
    }

    @GetMapping("/my")
    public List<BookingResponse> mine(Authentication auth) {
        return bookingService.myBookings(auth.getName());
    }

    // ADMIN only (enforced in SecurityConfig)
    @GetMapping
    public List<BookingResponse> all() {
        return bookingService.allBookings();
    }

    @DeleteMapping("/{id}")
    public BookingResponse cancel(@PathVariable Long id, Authentication auth) {
        boolean admin = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        return bookingService.cancel(id, auth.getName(), admin);
    }
}