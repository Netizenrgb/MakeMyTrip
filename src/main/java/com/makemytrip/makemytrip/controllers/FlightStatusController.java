package com.makemytrip.makemytrip.controllers;

import com.makemytrip.makemytrip.models.flight_status;
import com.makemytrip.makemytrip.services.FlightStatusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/flight-status")
@CrossOrigin(origins = "*")
public class FlightStatusController {

    @Autowired
    private FlightStatusService service;

    // 🔴 LIVE STATUS API
    @GetMapping("/{flightId}")
    public ResponseEntity<flight_status> getStatus(
            @PathVariable String flightId) {

        return ResponseEntity.ok(
                service.getLiveStatus(flightId)
        );
    }
}
