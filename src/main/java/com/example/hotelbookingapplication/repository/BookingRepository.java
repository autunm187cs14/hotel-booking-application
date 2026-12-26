package com.example.hotelbookingapplication.repository;

import com.example.hotelbookingapplication.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByUserEmailOrderByCheckInDateDesc(String email);

    @Query("""
           SELECT COUNT(b) > 0 FROM Booking b
           WHERE b.room.id = :roomId
             AND b.status = com.example.hotelbookingapplication.entity.BookingStatus.CONFIRMED
             AND b.checkInDate < :checkOut
             AND b.checkOutDate > :checkIn
           """)
    boolean existsOverlap(@Param("roomId") Long roomId,
                          @Param("checkIn") LocalDate checkIn,
                          @Param("checkOut") LocalDate checkOut);
}