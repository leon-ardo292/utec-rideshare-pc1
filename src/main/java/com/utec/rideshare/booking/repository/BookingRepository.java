package com.utec.rideshare.booking.repository;

import com.utec.rideshare.booking.domain.Booking;
import com.utec.rideshare.booking.domain.BookingStatus;
import java.time.ZonedDateTime;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    boolean existsBySpaceIdAndStatusAndStartTimeLessThanAndEndTimeGreaterThan(
            Long spaceId, BookingStatus status, ZonedDateTime endTime, ZonedDateTime startTime);

    Page<Booking> findByUserId(Long userId, Pageable pageable);

    Page<Booking> findByUserIdAndStatus(Long userId, BookingStatus status, Pageable pageable);
}
