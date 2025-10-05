package com.appdev.asynchclass.jaquez.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.appdev.asynchclass.jaquez.entity.PassengerEntity;
import com.appdev.asynchclass.jaquez.repository.PassengerRepository;

@Service
public class PassengerService {
    @Autowired
    private PassengerRepository passengerRepository;

    // Get all passengers
    public List<PassengerEntity> getAllPassengers() {
        return passengerRepository.findAll();
    }

    // Create new passenger
    public PassengerEntity postPassenger(PassengerEntity passenger) {
        return passengerRepository.save(passenger);
    }

}