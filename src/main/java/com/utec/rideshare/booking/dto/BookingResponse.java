package com.utec.rideshare.booking.dto;

import com.utec.rideshare.booking.domain.Booking;
import com.utec.rideshare.booking.domain.BookingStatus;
import java.time.ZonedDateTime;

public record BookingResponse(
        Long id,
        Long spaceId,
        String spaceName,
        Long userId,
        ZonedDateTime startTime,
        ZonedDateTime endTime,
        BookingStatus status
) {
    public static BookingResponse from(Booking booking) {
        return new BookingResponse(
                booking.getId(),
                booking.getSpace().getId(),
                booking.getSpace().getName(),
                booking.getUser().getId(),
                booking.getStartTime(),
                booking.getEndTime(),
                booking.getStatus());
    }
}
