package com.utec.rideshare.driver.controller;

import com.utec.rideshare.common.dto.PagedResponseDto;
import com.utec.rideshare.driver.dto.CreateDriverRequest;
import com.utec.rideshare.driver.dto.DriverResponse;
import com.utec.rideshare.driver.service.DriverService;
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
@RequestMapping("/drivers")
public class DriverController {
    private final DriverService driverService;

    public DriverController(DriverService driverService) {
        this.driverService = driverService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DriverResponse create(@Valid @RequestBody CreateDriverRequest request) {
        return driverService.create(request);
    }

    @GetMapping
    public ResponseEntity<PagedResponseDto<DriverResponse>> list(
            @PageableDefault(page = 0, size = 10) Pageable pageable) {
        Page<DriverResponse> driversPage = driverService.list(pageable);
        return ResponseEntity.ok(new PagedResponseDto<>(driversPage));
    }

    @GetMapping("/{id}")
    public DriverResponse findById(@PathVariable Long id) {
        return driverService.findById(id);
    }
}
