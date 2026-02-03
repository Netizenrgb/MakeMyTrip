package com.makemytrip.makemytrip.controllers;

import com.makemytrip.makemytrip.models.Seat;
import com.makemytrip.makemytrip.services.SeatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/seats")
public class SeatController {

    @Autowired
    private SeatService seatService;

    // Get seats for a flight
    @GetMapping("/flight/{flightId}")
    public List<Seat> getSeats(@PathVariable String flightId) {
        return seatService.getSeats(flightId);
    }

    // Select a seat
    @PostMapping("/select")
    public Seat selectSeat(
            @RequestParam String seatId,
            @RequestParam String userId) {
        return seatService.selectSeat(seatId, userId);
    }

    // 🔥 Seed seats for a flight
    @PostMapping("/seed/{flightId}")
    public List<Seat> seedSeats(@PathVariable String flightId) {
        return seatService.seedSeats(flightId);
    }
}
