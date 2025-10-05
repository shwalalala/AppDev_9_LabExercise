package com.appdev.asynchclass.jaquez.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.appdev.asynchclass.jaquez.entity.FlightEntity;
import com.appdev.asynchclass.jaquez.service.FlightService;

@RestController
@RequestMapping("/flights")
public class FlightController {
    @Autowired
    private FlightService flightService;

    // Display all flights
    @GetMapping
    public List<FlightEntity> getAllFlights() {
        return flightService.getAllFlights();
    }

    // Insert flight record
    @PostMapping
    public FlightEntity postFlight(@RequestBody FlightEntity flight) {
        return flightService.postFlight(flight);
    }

}