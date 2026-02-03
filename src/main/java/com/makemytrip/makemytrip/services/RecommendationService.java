package com.makemytrip.makemytrip.services;

import com.makemytrip.makemytrip.models.*;
import com.makemytrip.makemytrip.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class RecommendationService {

    @Autowired
    private BookingRepository bookingRepo;

    @Autowired
    private FlightRepository flightRepo;

    @Autowired
    private HotelRepository hotelRepo;

    @Autowired
    private UserPreferenceRepository prefRepo;

    public List<Map<String, String>> recommendFlights(String userId) {

        List<Booking> bookings = bookingRepo.findByUserId(userId);
        if (bookings.isEmpty()) return List.of();

        Booking last = bookings.get(bookings.size() - 1);
        if (!"FLIGHT".equals(last.getServiceType())) return List.of();

        Flight flight = flightRepo.findById(last.getServiceId()).orElse(null);
        if (flight == null) return List.of();

        String destination = flight.getTo();

        return List.of(
                Map.of(
                        "itemId", flight.getId(),
                        "type", "FLIGHT",
                        "reason", "You often travel to " + destination
                )
        );
    }

    public List<Map<String, String>> recommendHotels(String userId) {

        UserPreference pref = prefRepo.findByUserId(userId).orElse(null);
        String city = pref != null ? pref.getPreferredDestination() : "Mumbai";

        List<Hotel> hotels = hotelRepo.findByCity(city);
        if (hotels.isEmpty()) return List.of();

        Hotel hotel = hotels.get(0);

        return List.of(
                Map.of(
                        "itemId", hotel.getId(),
                        "type", "HOTEL",
                        "reason", "Recommended hotels in " + city
                )
        );
    }
}
