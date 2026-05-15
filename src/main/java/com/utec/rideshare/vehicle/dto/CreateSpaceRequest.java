package com.utec.rideshare.vehicle.dto;

import com.utec.rideshare.vehicle.domain.SpaceType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateSpaceRequest(
        @NotBlank String name,
        @NotBlank String location,
        @NotNull @Min(1) Integer capacity,
        @NotNull SpaceType type
) {
}
