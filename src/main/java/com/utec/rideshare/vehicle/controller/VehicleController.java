package com.utec.rideshare.vehicle.controller;

import com.utec.rideshare.common.dto.PagedResponseDto;
import com.utec.rideshare.vehicle.dto.CreateVehicleRequest;
import com.utec.rideshare.vehicle.dto.VehicleResponse;
import com.utec.rideshare.vehicle.service.VehicleService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/vehicles")
public class VehicleController {
    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VehicleResponse create(@Valid @RequestBody CreateVehicleRequest request) {
        return vehicleService.create(request);
    }

    @GetMapping
    public ResponseEntity<PagedResponseDto<VehicleResponse>> list(
            @PageableDefault(page = 0, size = 10) Pageable pageable) {
        Page<VehicleResponse> vehiclesPage = vehicleService.list(pageable);
        return ResponseEntity.ok(new PagedResponseDto<>(vehiclesPage));
    }

    @GetMapping("/{id}")
    public VehicleResponse findById(@PathVariable Long id) {
        return vehicleService.findById(id);
    }
}
