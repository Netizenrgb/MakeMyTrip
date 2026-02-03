package com.makemytrip.makemytrip.controllers;

import com.makemytrip.makemytrip.models.Booking;
import com.makemytrip.makemytrip.services.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bookings")
@CrossOrigin(origins = "*")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping("/flight")
    public Booking bookFlight(@RequestBody Booking booking) {
        return bookingService.createBooking(booking);
    }

    @PostMapping("/hotel")
    public Booking bookHotel(@RequestBody Booking booking) {
        return bookingService.createBooking(booking);
    }
}
