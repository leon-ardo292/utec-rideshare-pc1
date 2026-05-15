package com.utec.rideshare.vehicle.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record CreateVehicleRequest(
        @NotNull(message = "El driverId es obligatorio") Long driverId,
        @NotBlank(message = "La placa es obligatoria")
        @Pattern(regexp = "^[A-Z0-9-]{6,10}$", message = "La placa debe tener entre 6 y 10 caracteres validos") String plate,
        @NotBlank(message = "La marca es obligatoria") String brand,
        @NotBlank(message = "El modelo es obligatorio") String model,
        @NotNull(message = "El numero de asientos es obligatorio")
        @Min(value = 1, message = "El vehiculo debe tener al menos 1 asiento") Integer seats
) {
}
