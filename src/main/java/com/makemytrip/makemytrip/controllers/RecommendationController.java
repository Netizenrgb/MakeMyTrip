package com.makemytrip.makemytrip.controllers;

import com.makemytrip.makemytrip.services.RecommendationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/recommendations")
@CrossOrigin(origins = "*")
public class RecommendationController {

    @Autowired
    private RecommendationService service;

    @GetMapping("/flights")
    public List<Map<String, String>> flights(@RequestParam String userId) {
        return service.recommendFlights(userId);
    }

    @GetMapping("/hotels")
    public List<Map<String, String>> hotels(@RequestParam String userId) {
        return service.recommendHotels(userId);
    }
}
