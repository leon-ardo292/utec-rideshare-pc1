package com.utec.rideshare.ride.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.time.ZonedDateTime;

public record CreateRideRequest(
        @NotNull(message = "El driverId es obligatorio") Long driverId,
        @NotNull(message = "El vehicleId es obligatorio") Long vehicleId,
        @NotNull(message = "El originId es obligatorio") Long originId,
        @NotNull(message = "El destinationId es obligatorio") Long destinationId,
        @NotNull(message = "La fecha de salida es obligatoria")
        @Future(message = "La fecha de salida debe ser futura") ZonedDateTime departureTime,
        @NotNull(message = "Los asientos disponibles son obligatorios")
        @Min(value = 1, message = "Debe haber al menos 1 asiento disponible") Integer availableSeats
) {
}
