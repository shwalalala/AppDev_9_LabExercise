package com.appdev.asynchclass.jaquez.repository;

import com.appdev.asynchclass.jaquez.entity.FlightEntity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FlightRepository extends JpaRepository<FlightEntity, Long> { 
    FlightEntity findByFlightid(Long flightid);
    FlightEntity findByOriginairport(String originairport);
    FlightEntity findByDestinationairport(String destinationairport);
    FlightEntity findByFlightdate(java.sql.Date flightdate);
    FlightEntity findByDepttime(java.sql.Time depttime);
    FlightEntity findByArrtime(java.sql.Time arrtime);

}

