package com.utec.rideshare.vehicle.dto;

import com.utec.rideshare.vehicle.domain.SpaceType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateSpaceRequest(
        @NotBlank(message = "El nombre es obligatorio") String name,
        @NotBlank(message = "La ubicacion es obligatoria") String location,
        @NotNull(message = "La capacidad es obligatoria")
        @Min(value = 1, message = "La capacidad minima es 1") Integer capacity,
        @NotNull(message = "El tipo es obligatorio") SpaceType type
) {
}
