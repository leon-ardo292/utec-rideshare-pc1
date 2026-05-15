package com.utec.rideshare.ride.controller;

import com.utec.rideshare.common.dto.PagedResponseDto;
import com.utec.rideshare.ride.dto.CreateRideRequest;
import com.utec.rideshare.ride.dto.RideResponse;
import com.utec.rideshare.ride.service.RideService;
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
@RequestMapping("/rides")
public class RideController {
    private final RideService rideService;

    public RideController(RideService rideService) {
        this.rideService = rideService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RideResponse create(@Valid @RequestBody CreateRideRequest request) {
        return rideService.create(request);
    }

    @GetMapping
    public ResponseEntity<PagedResponseDto<RideResponse>> list(
            @PageableDefault(page = 0, size = 10) Pageable pageable) {
        Page<RideResponse> ridesPage = rideService.list(pageable);
        return ResponseEntity.ok(new PagedResponseDto<>(ridesPage));
    }

    @GetMapping("/{id}")
    public RideResponse findById(@PathVariable Long id) {
        return rideService.findById(id);
    }
}
