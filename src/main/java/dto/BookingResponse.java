package com.example.hotelbookingapplication.dto;

import com.example.hotelbookingapplication.entity.Booking;
import java.math.BigDecimal;
import java.time.LocalDate;

public record BookingResponse(
        Long id, Long roomId, String roomNumber, String hotelName,
        LocalDate checkInDate, LocalDate checkOutDate,
        BigDecimal totalPrice, String status) {

    public static BookingResponse from(Booking b) {
        return new BookingResponse(
                b.getId(),
                b.getRoom().getId(),
                b.getRoom().getRoomNumber(),
                b.getRoom().getHotel().getName(),
                b.getCheckInDate(),
                b.getCheckOutDate(),
                b.getTotalPrice(),
                b.getStatus().name());
    }
}