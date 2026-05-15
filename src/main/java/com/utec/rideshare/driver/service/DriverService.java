package com.utec.rideshare.driver.service;

import com.utec.rideshare.driver.domain.Driver;
import com.utec.rideshare.driver.dto.CreateDriverRequest;
import com.utec.rideshare.driver.dto.DriverResponse;
import com.utec.rideshare.driver.repository.DriverRepository;
import com.utec.rideshare.exception.ResourceNotFoundException;
import com.utec.rideshare.user.domain.User;
import com.utec.rideshare.user.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class DriverService {
    private final DriverRepository driverRepository;
    private final UserRepository userRepository;

    public DriverService(DriverRepository driverRepository, UserRepository userRepository) {
        this.driverRepository = driverRepository;
        this.userRepository = userRepository;
    }

    public DriverResponse create(CreateDriverRequest request) {
        if (driverRepository.existsByLicenseNumber(request.licenseNumber())) {
            throw new IllegalArgumentException("License number already exists");
        }
        if (driverRepository.existsByUserId(request.userId())) {
            throw new IllegalArgumentException("User already has a driver profile");
        }
        User user = userRepository.findById(request.userId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return toResponse(driverRepository.save(new Driver(user, request.licenseNumber())));
    }

    public Page<DriverResponse> list(Pageable pageable) {
        return driverRepository.findAll(pageable).map(this::toResponse);
    }

    public DriverResponse findById(Long id) {
        return driverRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Driver not found"));
    }

    private DriverResponse toResponse(Driver driver) {
        DriverResponse response = new DriverResponse();
        response.setId(driver.getId());
        response.setUserId(driver.getUser().getId());
        response.setUsername(driver.getUser().getUsername());
        response.setLicenseNumber(driver.getLicenseNumber());
        response.setRating(driver.getRating());
        return response;
    }
}
