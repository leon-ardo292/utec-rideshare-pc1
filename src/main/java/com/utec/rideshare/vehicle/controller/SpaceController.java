package com.utec.rideshare.vehicle.controller;

import com.utec.rideshare.common.dto.PagedResponseDto;
import com.utec.rideshare.vehicle.dto.CreateSpaceRequest;
import com.utec.rideshare.vehicle.dto.SpaceResponse;
import com.utec.rideshare.vehicle.service.SpaceService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<PagedResponseDto<SpaceResponse>> list(
            @RequestParam(defaultValue = "all") String type,
            @RequestParam(required = false) Integer minCapacity,
            @PageableDefault(page = 0, size = 10) Pageable pageable) {
        Page<SpaceResponse> spacesPage = spaceService.listAvailable(type, minCapacity, pageable);
        return ResponseEntity.ok(new PagedResponseDto<>(spacesPage));
    }
}
