package com.example.hotelbookingapplication.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record BookingRequest(
        @NotNull(message = "Room id is required") Long roomId,
        @NotNull(message = "Check-in date is required") LocalDate checkInDate,
        @NotNull(message = "Check-out date is required") LocalDate checkOutDate) {}