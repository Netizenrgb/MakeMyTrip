package com.makemytrip.makemytrip.controllers;

import com.makemytrip.makemytrip.models.HotelRoom;
import com.makemytrip.makemytrip.services.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rooms")
public class RoomController {

    @Autowired
    private RoomService roomService;

    @GetMapping("/hotel/{hotelId}")
    public List<HotelRoom> getRooms(@PathVariable String hotelId) {
        return roomService.getRooms(hotelId);
    }

    @PostMapping("/select")
    public HotelRoom selectRoom(
            @RequestParam String roomId,
            @RequestParam String userId) {
        return roomService.selectRoom(roomId, userId);
    }

    @PostMapping("/seed/{hotelId}")
    public List<HotelRoom> seedRooms(@PathVariable String hotelId) {
        return roomService.seedRooms(hotelId);
    }



}
