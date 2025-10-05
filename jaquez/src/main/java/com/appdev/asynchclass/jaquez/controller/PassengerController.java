package com.appdev.asynchclass.jaquez.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.appdev.asynchclass.jaquez.entity.PassengerEntity;
import com.appdev.asynchclass.jaquez.service.PassengerService;

@RestController
@RequestMapping("/passengers")
public class PassengerController {
    @Autowired
    private PassengerService passengerService;

    @GetMapping
    public List<PassengerEntity> getAllPassengers() {
        return passengerService.getAllPassengers();
    }

    @PostMapping
    public PassengerEntity postPassenger(@RequestBody PassengerEntity passenger) {
        return passengerService.postPassenger(passenger);
    }
}