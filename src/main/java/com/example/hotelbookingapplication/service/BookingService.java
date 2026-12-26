package com.example.hotelbookingapplication.service;

import com.example.hotelbookingapplication.dto.BookingRequest;
import com.example.hotelbookingapplication.dto.BookingResponse;
import com.example.hotelbookingapplication.entity.Booking;
import com.example.hotelbookingapplication.entity.BookingStatus;
import com.example.hotelbookingapplication.entity.Room;
import com.example.hotelbookingapplication.entity.User;
import com.example.hotelbookingapplication.exception.BadRequestException;
import com.example.hotelbookingapplication.exception.ForbiddenException;
import com.example.hotelbookingapplication.exception.ResourceNotFoundException;
import com.example.hotelbookingapplication.repository.BookingRepository;
import com.example.hotelbookingapplication.repository.RoomRepository;
import com.example.hotelbookingapplication.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;
    private final UserRepository userRepository;

    public BookingService(BookingRepository bookingRepository,
                          RoomRepository roomRepository,
                          UserRepository userRepository) {
        this.bookingRepository = bookingRepository;
        this.roomRepository = roomRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public BookingResponse create(String email, BookingRequest req) {
        if (!req.checkOutDate().isAfter(req.checkInDate()))
            throw new BadRequestException("Check-out must be after check-in");
        if (req.checkInDate().isBefore(LocalDate.now()))
            throw new BadRequestException("Check-in cannot be in the past");

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Room room = roomRepository.findByIdForUpdate(req.roomId())
                .orElseThrow(() -> new ResourceNotFoundException("Room not found: " + req.roomId()));

        if (!Boolean.TRUE.equals(room.getAvailable()))
            throw new BadRequestException("Room is not available for booking");
        if (bookingRepository.existsOverlap(room.getId(), req.checkInDate(), req.checkOutDate()))
            throw new BadRequestException("Room is already booked for these dates");

        long nights = ChronoUnit.DAYS.between(req.checkInDate(), req.checkOutDate());
        BigDecimal total = room.getPrice().multiply(BigDecimal.valueOf(nights));

        Booking saved = bookingRepository.save(
                new Booking(user, room, req.checkInDate(), req.checkOutDate(), total));
        return BookingResponse.from(saved);
    }

    @Transactional(readOnly = true)
    public List<BookingResponse> myBookings(String email) {
        return bookingRepository.findByUserEmailOrderByCheckInDateDesc(email)
                .stream().map(BookingResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public List<BookingResponse> allBookings() {
        return bookingRepository.findAll().stream().map(BookingResponse::from).toList();
    }

    @Transactional
    public BookingResponse cancel(Long id, String email, boolean isAdmin) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found: " + id));
        if (!isAdmin && !booking.getUser().getEmail().equals(email))
            throw new ForbiddenException("You can only cancel your own bookings");
        if (booking.getStatus() == BookingStatus.CANCELLED)
            throw new BadRequestException("Booking is already cancelled");
        booking.setStatus(BookingStatus.CANCELLED);
        return BookingResponse.from(booking);
    }
}