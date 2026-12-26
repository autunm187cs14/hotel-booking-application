package com.example.hotelbookingapplication.repository;

import com.example.hotelbookingapplication.entity.Room;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RoomRepository extends JpaRepository<Room, Long> {

    List<Room> findByHotelId(Long hotelId);

    // Locks the room row so two people cannot book the same dates at the same moment
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT r FROM Room r WHERE r.id = :id")
    Optional<Room> findByIdForUpdate(@Param("id") Long id);

    @Query("""
           SELECT r FROM Room r
           WHERE r.available = true
             AND LOWER(r.hotel.location) LIKE LOWER(CONCAT('%', :location, '%'))
             AND NOT EXISTS (
                SELECT b.id FROM Booking b
                WHERE b.room = r
                  AND b.status = com.example.hotelbookingapplication.entity.BookingStatus.CONFIRMED
                  AND b.checkInDate < :checkOut
                  AND b.checkOutDate > :checkIn)
           """)
    List<Room> findAvailable(@Param("location") String location,
                             @Param("checkIn") LocalDate checkIn,
                             @Param("checkOut") LocalDate checkOut);
}