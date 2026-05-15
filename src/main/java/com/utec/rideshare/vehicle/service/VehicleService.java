package com.utec.rideshare.vehicle.service;

import com.utec.rideshare.driver.domain.Driver;
import com.utec.rideshare.driver.repository.DriverRepository;
import com.utec.rideshare.exception.ResourceNotFoundException;
import com.utec.rideshare.vehicle.domain.Vehicle;
import com.utec.rideshare.vehicle.dto.CreateVehicleRequest;
import com.utec.rideshare.vehicle.dto.VehicleResponse;
import com.utec.rideshare.vehicle.repository.VehicleRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class VehicleService {
    private final VehicleRepository vehicleRepository;
    private final DriverRepository driverRepository;

    public VehicleService(VehicleRepository vehicleRepository, DriverRepository driverRepository) {
        this.vehicleRepository = vehicleRepository;
        this.driverRepository = driverRepository;
    }

    public VehicleResponse create(CreateVehicleRequest request) {
        if (vehicleRepository.existsByPlate(request.plate())) {
            throw new IllegalArgumentException("Vehicle plate already exists");
        }
        Driver driver = driverRepository.findById(request.driverId())
                .orElseThrow(() -> new ResourceNotFoundException("Driver not found"));
        Vehicle vehicle = new Vehicle(driver, request.plate(), request.brand(), request.model(), request.seats());
        return toResponse(vehicleRepository.save(vehicle));
    }

    public Page<VehicleResponse> list(Pageable pageable) {
        return vehicleRepository.findAll(pageable).map(this::toResponse);
    }

    public VehicleResponse findById(Long id) {
        return vehicleRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found"));
    }

    private VehicleResponse toResponse(Vehicle vehicle) {
        VehicleResponse response = new VehicleResponse();
        response.setId(vehicle.getId());
        response.setDriverId(vehicle.getDriver().getId());
        response.setPlate(vehicle.getPlate());
        response.setBrand(vehicle.getBrand());
        response.setModel(vehicle.getModel());
        response.setSeats(vehicle.getSeats());
        return response;
    }
}
