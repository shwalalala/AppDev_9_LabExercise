package com.appdev.asynchclass.jaquez.entity;

import jakarta.persistence.*;

import java.sql.Date;
import java.sql.Time;

@Entity
@Table(name = "flightEntity")
public class FlightEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long flightid;

    private String originairport;
    private String destinationairport;
    private Date flightdate;
    private Time depttime;
    private Time arrtime;

    public FlightEntity() { }

    public FlightEntity(String originairport, String destinationairport,
                Date flightdate, Time depttime, Time arrtime) {
        this.originairport = originairport;
        this.destinationairport = destinationairport;
        this.flightdate = flightdate;
        this.depttime = depttime;
        this.arrtime = arrtime;
    }

    // getters & setters
    public Long getFlightid() { return flightid; }

    public String getOriginairport() { return originairport; }
    public void setOriginairport(String originairport) { this.originairport = originairport; }

    public String getDestinationairport() { return destinationairport; }
    public void setDestinationairport(String destinationairport) { this.destinationairport = destinationairport; }

    public Date getFlightdate() { return flightdate; }
    public void setFlightdate(Date flightdate) { this.flightdate = flightdate; }

    public Time getDepttime() { return depttime; }
    public void setDepttime(Time depttime) { this.depttime = depttime; }

    public Time getArrtime() { return arrtime; }
    public void setArrtime(Time arrtime) { this.arrtime = arrtime; }
}
