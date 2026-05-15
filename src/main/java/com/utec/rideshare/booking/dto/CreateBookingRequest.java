package com.utec.rideshare.booking.dto;

import jakarta.validation.constraints.NotNull;
import java.time.ZonedDateTime;

public record CreateBookingRequest(
        @NotNull Long spaceId,
        @NotNull ZonedDateTime startTime,
        @NotNull ZonedDateTime endTime
) {
}
