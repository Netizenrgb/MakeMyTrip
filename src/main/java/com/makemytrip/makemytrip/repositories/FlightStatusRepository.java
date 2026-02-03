package com.makemytrip.makemytrip.repositories;


import com.makemytrip.makemytrip.models.flight_status;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface FlightStatusRepository
        extends MongoRepository<flight_status, String> {

    Optional<flight_status> findByFlightId(String flightId);
}
