package com.appdev.asynchclass.jaquez.entity;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "passengerEntity")
public class PassengerEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long passengerid;

    private String firstname;
    private String lastname;
    private Date bdate;

    public PassengerEntity() {}

    public PassengerEntity(String firstname, String lastname, Date bdate) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.bdate = bdate;
    }

    // Getters and setters
    public Long getId() { return passengerid; }

    public String getFirstname() { return firstname; }
    public void setFirstname(String firstname) { this.firstname = firstname; }

    public String getLastname() { return lastname; }
    public void setLastname(String lastname) { this.lastname = lastname; }

    public Date getBdate() { return bdate; }
    public void setBdate(Date bdate) { this.bdate = bdate; }
}
