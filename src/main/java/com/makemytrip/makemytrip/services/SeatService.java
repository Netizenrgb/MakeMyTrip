package com.makemytrip.makemytrip.services;

import com.makemytrip.makemytrip.models.Seat;
import com.makemytrip.makemytrip.models.UserPreference;
import com.makemytrip.makemytrip.repositories.SeatRepository;
import com.makemytrip.makemytrip.repositories.UserPreferenceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SeatService {

    @Autowired
    private SeatRepository seatRepo;

    @Autowired
    private UserPreferenceRepository prefRepo;

    public List<Seat> getSeats(String flightId) {
        return seatRepo.findByFlightId(flightId);
    }

    public Seat selectSeat(String seatId, String userId) {
        Seat seat = seatRepo.findById(seatId)
                .orElseThrow(() -> new RuntimeException("Seat not found"));

        if (seat.isBooked()) {
            throw new RuntimeException("Seat already booked");
        }

        seat.setBooked(true);

        saveSeatPreference(userId, seat.getSeatType());

        return seatRepo.save(seat);
    }

    private void saveSeatPreference(String userId, String seatType) {
        UserPreference pref = prefRepo
                .findByUserId(userId)
                .orElse(new UserPreference());

        pref.setUserId(userId);
        pref.setPreferredSeatType(seatType);

        prefRepo.save(pref);
    }

    // 🔥 SEED SEATS (IMPORTANT)
    public List<Seat> seedSeats(String flightId) {
        List<Seat> seats = new ArrayList<>();

        for (int row = 1; row <= 10; row++) {
            for (char col = 'A'; col <= 'F'; col++) {
                Seat seat = new Seat();
                seat.setFlightId(flightId);
                seat.setSeatNumber(row + "" + col);

                if (row <= 2) {
                    seat.setSeatType("PREMIUM");
                    seat.setPrice(1500);
                } else {
                    seat.setSeatType("STANDARD");
                    seat.setPrice(500);
                }

                seat.setBooked(false);
                seats.add(seat);
            }
        }

        return seatRepo.saveAll(seats);
    }
}

