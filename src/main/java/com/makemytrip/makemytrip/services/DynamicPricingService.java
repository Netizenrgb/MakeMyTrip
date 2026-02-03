package com.makemytrip.makemytrip.services;

import com.makemytrip.makemytrip.models.Flight;
import com.makemytrip.makemytrip.models.UserPreference;
import com.makemytrip.makemytrip.repositories.FlightRepository;
import com.makemytrip.makemytrip.repositories.UserPreferenceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class DynamicPricingService {

    @Autowired
    private FlightRepository flightRepo;

    @Autowired
    private UserPreferenceRepository prefRepo;

    // 🔥 MAIN METHOD (THIS WAS MISSING)
    public double calculatePrice(String flightId, String userId) {

        Flight flight = flightRepo.findById(flightId)
                .orElseThrow(() -> new RuntimeException("Flight not found"));

        double basePrice = flight.getPrice();

        // ✅ CHECK PRICE FREEZE
        UserPreference pref = prefRepo.findByUserId(userId).orElse(null);
        if (pref != null && pref.getPriceFreezeUntil() != null &&
                pref.getPriceFreezeUntil().isAfter(LocalDateTime.now())) {
            return basePrice; // ⛔ Ignore dynamic pricing
        }

        double multiplier = 1.0;

        // 🎉 HOLIDAY LOGIC (mock)
        if (isHoliday()) {
            multiplier += 0.20;
        }

        // 📈 HIGH DEMAND
        if (flight.getAvailableSeats() < 30) {
            multiplier += 0.15;
        }

        // ⛳ LOW SEATS
        if (flight.getAvailableSeats() < 10) {
            multiplier += 0.10;
        }

        double finalPrice = basePrice * multiplier;

        // 📝 save back (price history support later)
        flight.setPrice(finalPrice);
        flightRepo.save(flight);

        return finalPrice;
    }

    private boolean isHoliday() {
        // mock holiday logic
        return LocalDateTime.now().getMonthValue() == 12;
    }
}
