package com.makemytrip.makemytrip.controllers;

import com.makemytrip.makemytrip.services.DynamicPricingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pricing")
@CrossOrigin(origins = "*")
public class PricingController {

    @Autowired
    private DynamicPricingService pricingService;

    @GetMapping("/flight")
    public double getDynamicPrice(
            @RequestParam String flightId,
            @RequestParam String userId) {

        return pricingService.calculatePrice(flightId, userId);
    }
}
