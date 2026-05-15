package com.utec.rideshare.vehicle.controller;

import com.utec.rideshare.vehicle.dto.CreateSpaceRequest;
import com.utec.rideshare.vehicle.dto.SpaceResponse;
import com.utec.rideshare.vehicle.service.SpaceService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SpaceController {
    private final SpaceService spaceService;

    public SpaceController(SpaceService spaceService) {
        this.spaceService = spaceService;
    }

    @PostMapping("/spaces")
    @ResponseStatus(HttpStatus.CREATED)
    public SpaceResponse create(@Valid @RequestBody CreateSpaceRequest request) {
        return spaceService.create(request);
    }

    @GetMapping("/spaces")
    public Page<SpaceResponse> list(
            @RequestParam(defaultValue = "all") String type,
            @RequestParam(required = false) Integer minCapacity,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return spaceService.listAvailable(type, minCapacity, PageRequest.of(page, size));
    }
}
