package com.appdev.asynchclass.jaquez.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.appdev.asynchclass.jaquez.entity.FlightEntity;
import com.appdev.asynchclass.jaquez.repository.FlightRepository;

@Service
public class FlightService {
    @Autowired
    private FlightRepository flightRepository;

    // Get all flights
    public List<FlightEntity> getAllFlights() {
        return flightRepository.findAll();
    }

    // Create new flight
    public FlightEntity postFlight(FlightEntity flight) {
        return flightRepository.save(flight);
    }

}