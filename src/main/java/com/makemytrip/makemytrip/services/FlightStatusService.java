package com.makemytrip.makemytrip.services;

import com.makemytrip.makemytrip.models.flight_status;
import com.makemytrip.makemytrip.repositories.FlightStatusRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class FlightStatusService {

    @Autowired
    private FlightStatusRepository repository;

    private static final String[] STATUSES =
            {"ON_TIME", "DELAYED", "BOARDING"};

    private static final String[] DELAY_REASONS =
            {"Weather", "Technical Issue", "ATC Clearance", "Crew Delay"};

    // 🎯 GET LIVE STATUS (Mock)
    public flight_status getLiveStatus(String flightId) {

        flight_status status = repository
                .findByFlightId(flightId)
                .orElseGet(() -> createInitialStatus(flightId));

        simulateUpdate(status);
        return repository.save(status);
    }

    // Initial status
    private flight_status createInitialStatus(String flightId) {
        flight_status status = new flight_status();
        status.setFlightId(flightId);
        status.setStatus("ON_TIME");
        status.setEstimatedArrival(LocalDateTime.now().plusHours(2));
        status.setLastUpdated(LocalDateTime.now());
        return status;
    }

    // 🔄 Simulate real-time change
    private void simulateUpdate(flight_status status) {

        Random random = new Random();
        int chance = random.nextInt(100);

        if (chance < 30) { // 30% chance of delay
            status.setStatus("DELAYED");
            status.setDelayReason(
                    DELAY_REASONS[random.nextInt(DELAY_REASONS.length)]
            );
            status.setEstimatedArrival(
                    status.getEstimatedArrival().plusMinutes(30)
            );

            // 📢 MOCK PUSH NOTIFICATION
            System.out.println(
                    "📢 PUSH: Flight " + status.getFlightId()
                            + " delayed due to " + status.getDelayReason()
            );
        }

        status.setLastUpdated(LocalDateTime.now());
    }
}
