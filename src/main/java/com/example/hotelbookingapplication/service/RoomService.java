
package com.example.hotelbookingapplication.service;

import com.example.hotelbookingapplication.entity.Hotel;
import com.example.hotelbookingapplication.entity.Room;
import com.example.hotelbookingapplication.exception.ResourceNotFoundException;
import com.example.hotelbookingapplication.repository.HotelRepository;
import com.example.hotelbookingapplication.repository.RoomRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RoomService {

    private final RoomRepository roomRepository;
    private final HotelRepository hotelRepository;

    public RoomService(RoomRepository roomRepository,
                       HotelRepository hotelRepository) {
        this.roomRepository = roomRepository;
        this.hotelRepository = hotelRepository;
    }

    // CREATE ROOM
    @Transactional
    public Room createRoom(Room room) {

        if (room.getHotel() == null ||
                room.getHotel().getId() == null) {
            throw new IllegalArgumentException(
                    "Hotel ID is required");
        }

        Long hotelId = room.getHotel().getId();

        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Hotel not found with id: " + hotelId));

        room.setId(null);
        room.setHotel(hotel);

        return roomRepository.save(room);
    }

    // GET ALL ROOMS
    @Transactional(readOnly = true)
    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    // GET ROOM BY ID
    @Transactional(readOnly = true)
    public Room getRoomById(Long id) {

        return roomRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Room not found with id: " + id));
    }

    // GET ROOMS BY HOTEL ID
    @Transactional(readOnly = true)
    public List<Room> getRoomsByHotelId(Long hotelId) {

        if (!hotelRepository.existsById(hotelId)) {
            throw new ResourceNotFoundException(
                    "Hotel not found with id: " + hotelId);
        }

        return roomRepository.findByHotelId(hotelId);
    }

    // UPDATE ROOM
    @Transactional
    public Room updateRoom(Long id, Room roomDetails) {

        Room existingRoom = getRoomById(id);

        existingRoom.setRoomNumber(
                roomDetails.getRoomNumber());

        existingRoom.setRoomType(
                roomDetails.getRoomType());

        existingRoom.setPrice(
                roomDetails.getPrice());

        existingRoom.setAvailable(
                roomDetails.getAvailable());

        if (roomDetails.getHotel() != null &&
                roomDetails.getHotel().getId() != null) {

            Long hotelId = roomDetails.getHotel().getId();

            Hotel hotel = hotelRepository.findById(hotelId)
                    .orElseThrow(() ->
                            new ResourceNotFoundException(
                                    "Hotel not found with id: " + hotelId));

            existingRoom.setHotel(hotel);
        }

        return roomRepository.save(existingRoom);
    }

    // DELETE ROOM
    @Transactional
    public void deleteRoom(Long id) {

        Room room = getRoomById(id);

        roomRepository.delete(room);
    }
}
