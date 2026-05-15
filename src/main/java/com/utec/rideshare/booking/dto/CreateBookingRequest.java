package com.utec.rideshare.booking.dto;

import jakarta.validation.constraints.NotNull;
import java.time.ZonedDateTime;

public record CreateBookingRequest(
        @NotNull(message = "El spaceId es obligatorio") Long spaceId,
        @NotNull(message = "El startTime es obligatorio") ZonedDateTime startTime,
        @NotNull(message = "El endTime es obligatorio") ZonedDateTime endTime
) {
}
