package com.cts.project.packageservice.controller;

import com.cts.project.packageservice.model.FlightAvailability;
import com.cts.project.packageservice.service.FlightAvailabilityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/flight-availability")
public class FlightAvailabilityController {

    @Autowired
    private FlightAvailabilityService service;

    @GetMapping("/search")
    public List<FlightAvailability> searchFlightsByDate(
            @RequestParam String departureCity,
            @RequestParam String destinationCity,
            @RequestParam String departureDate) {
        LocalDate date = LocalDate.parse(departureDate);
        return service.searchFlightsByDate(departureCity, destinationCity, date);
    }
}

