package com.utec.rideshare.ride.service;

import com.utec.rideshare.coordinate.domain.Coordinate;
import com.utec.rideshare.coordinate.repository.CoordinateRepository;
import com.utec.rideshare.driver.domain.Driver;
import com.utec.rideshare.driver.repository.DriverRepository;
import com.utec.rideshare.exception.ResourceNotFoundException;
import com.utec.rideshare.ride.domain.Ride;
import com.utec.rideshare.ride.dto.CreateRideRequest;
import com.utec.rideshare.ride.dto.RideResponse;
import com.utec.rideshare.ride.repository.RideRepository;
import com.utec.rideshare.vehicle.domain.Vehicle;
import com.utec.rideshare.vehicle.repository.VehicleRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class RideService {
    private final RideRepository rideRepository;
    private final DriverRepository driverRepository;
    private final VehicleRepository vehicleRepository;
    private final CoordinateRepository coordinateRepository;

    public RideService(
            RideRepository rideRepository,
            DriverRepository driverRepository,
            VehicleRepository vehicleRepository,
            CoordinateRepository coordinateRepository) {
        this.rideRepository = rideRepository;
        this.driverRepository = driverRepository;
        this.vehicleRepository = vehicleRepository;
        this.coordinateRepository = coordinateRepository;
    }

    public RideResponse create(CreateRideRequest request) {
        Driver driver = driverRepository.findById(request.driverId())
                .orElseThrow(() -> new ResourceNotFoundException("Driver not found"));
        Vehicle vehicle = vehicleRepository.findById(request.vehicleId())
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found"));
        if (!vehicle.getDriver().getId().equals(driver.getId())) {
            throw new IllegalArgumentException("Vehicle does not belong to driver");
        }
        Coordinate origin = coordinateRepository.findById(request.originId())
                .orElseThrow(() -> new ResourceNotFoundException("Origin coordinate not found"));
        Coordinate destination = coordinateRepository.findById(request.destinationId())
                .orElseThrow(() -> new ResourceNotFoundException("Destination coordinate not found"));
        Ride ride = new Ride(driver, vehicle, origin, destination, request.departureTime(), request.availableSeats());
        return toResponse(rideRepository.save(ride));
    }

    public Page<RideResponse> list(Pageable pageable) {
        return rideRepository.findAll(pageable).map(this::toResponse);
    }

    public RideResponse findById(Long id) {
        return rideRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Ride not found"));
    }

    private RideResponse toResponse(Ride ride) {
        RideResponse response = new RideResponse();
        response.setId(ride.getId());
        response.setDriverId(ride.getDriver().getId());
        response.setVehicleId(ride.getVehicle().getId());
        response.setOriginId(ride.getOrigin().getId());
        response.setDestinationId(ride.getDestination().getId());
        response.setDepartureTime(ride.getDepartureTime());
        response.setAvailableSeats(ride.getAvailableSeats());
        response.setStatus(ride.getStatus());
        return response;
    }
}
