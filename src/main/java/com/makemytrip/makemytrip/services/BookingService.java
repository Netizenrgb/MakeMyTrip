package com.makemytrip.makemytrip.services;

import com.makemytrip.makemytrip.models.*;
import com.makemytrip.makemytrip.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepo;

    @Autowired
    private FlightRepository flightRepo;

    @Autowired
    private UserPreferenceRepository prefRepo;

    public Booking createBooking(Booking booking) {

        booking.setBookingTime(LocalDateTime.now());
        booking.setRefundStatus("NOT_APPLICABLE");

        if ("FLIGHT".equals(booking.getServiceType())) {
            Flight flight = flightRepo.findById(booking.getServiceId())
                    .orElseThrow(() -> new RuntimeException("Flight not found"));

            saveFlightPreference(booking.getUserId(), flight);
        }

        return bookingRepo.save(booking);
    }

    private void saveFlightPreference(String userId, Flight flight) {
        UserPreference pref = prefRepo
                .findByUserId(userId)
                .orElse(new UserPreference());

        pref.setUserId(userId);
        pref.setPreferredDestination(flight.getTo());
        prefRepo.save(pref);
    }
}
