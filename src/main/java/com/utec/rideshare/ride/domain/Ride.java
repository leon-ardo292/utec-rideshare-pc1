package com.utec.rideshare.ride.domain;

import com.utec.rideshare.coordinate.domain.Coordinate;
import com.utec.rideshare.driver.domain.Driver;
import com.utec.rideshare.vehicle.domain.Vehicle;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import java.time.ZonedDateTime;

@Entity
public class Ride {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Driver driver;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Vehicle vehicle;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Coordinate origin;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Coordinate destination;

    @Column(nullable = false)
    private ZonedDateTime departureTime;

    @Column(nullable = false)
    private Integer availableSeats;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RideStatus status = RideStatus.SCHEDULED;

    protected Ride() {
    }

    public Ride(
            Driver driver,
            Vehicle vehicle,
            Coordinate origin,
            Coordinate destination,
            ZonedDateTime departureTime,
            Integer availableSeats) {
        this.driver = driver;
        this.vehicle = vehicle;
        this.origin = origin;
        this.destination = destination;
        this.departureTime = departureTime;
        this.availableSeats = availableSeats;
    }

    public Long getId() {
        return id;
    }

    public Driver getDriver() {
        return driver;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public Coordinate getOrigin() {
        return origin;
    }

    public Coordinate getDestination() {
        return destination;
    }

    public ZonedDateTime getDepartureTime() {
        return departureTime;
    }

    public Integer getAvailableSeats() {
        return availableSeats;
    }

    public RideStatus getStatus() {
        return status;
    }
}
