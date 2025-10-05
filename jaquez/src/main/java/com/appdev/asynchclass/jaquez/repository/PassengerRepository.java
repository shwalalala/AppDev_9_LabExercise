package com.appdev.asynchclass.jaquez.repository;

import com.appdev.asynchclass.jaquez.entity.PassengerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PassengerRepository extends JpaRepository<PassengerEntity, Long> { 
    PassengerEntity findByPassengerid(Long passengerid);
    PassengerEntity findByFirstname(String firstname);
    PassengerEntity findByLastname(String lastname);
    PassengerEntity findByBdate(java.sql.Date bdate);

}
