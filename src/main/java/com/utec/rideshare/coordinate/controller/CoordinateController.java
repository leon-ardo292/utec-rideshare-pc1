package com.utec.rideshare.coordinate.controller;

import com.utec.rideshare.common.dto.PagedResponseDto;
import com.utec.rideshare.coordinate.dto.CoordinateRequest;
import com.utec.rideshare.coordinate.dto.CoordinateResponse;
import com.utec.rideshare.coordinate.service.CoordinateService;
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
@RequestMapping("/coordinates")
public class CoordinateController {
    private final CoordinateService coordinateService;

    public CoordinateController(CoordinateService coordinateService) {
        this.coordinateService = coordinateService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CoordinateResponse create(@Valid @RequestBody CoordinateRequest request) {
        return coordinateService.create(request);
    }

    @GetMapping
    public ResponseEntity<PagedResponseDto<CoordinateResponse>> list(
            @PageableDefault(page = 0, size = 10) Pageable pageable) {
        Page<CoordinateResponse> coordinatesPage = coordinateService.list(pageable);
        return ResponseEntity.ok(new PagedResponseDto<>(coordinatesPage));
    }

    @GetMapping("/{id}")
    public CoordinateResponse findById(@PathVariable Long id) {
        return coordinateService.findById(id);
    }
}
