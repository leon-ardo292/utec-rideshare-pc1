package com.utec.rideshare.booking.service;

import com.utec.rideshare.booking.domain.Booking;
import com.utec.rideshare.booking.domain.BookingStatus;
import com.utec.rideshare.booking.dto.BookingResponse;
import com.utec.rideshare.booking.dto.CreateBookingRequest;
import com.utec.rideshare.booking.repository.BookingRepository;
import com.utec.rideshare.exception.BookingOverlapException;
import com.utec.rideshare.exception.InvalidBookingTimeException;
import com.utec.rideshare.exception.SpaceNotFoundException;
import com.utec.rideshare.exception.SpaceUnavailableException;
import com.utec.rideshare.user.domain.User;
import com.utec.rideshare.user.repository.UserRepository;
import com.utec.rideshare.vehicle.domain.Space;
import com.utec.rideshare.vehicle.domain.SpaceStatus;
import com.utec.rideshare.vehicle.repository.SpaceRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;
    private final SpaceRepository spaceRepository;
    private final UserRepository userRepository;

    public BookingService(
            BookingRepository bookingRepository,
            SpaceRepository spaceRepository,
            UserRepository userRepository) {
        this.bookingRepository = bookingRepository;
        this.spaceRepository = spaceRepository;
        this.userRepository = userRepository;
    }

    public BookingResponse create(CreateBookingRequest request, Authentication authentication) {
        if (!request.endTime().isAfter(request.startTime())) {
            throw new InvalidBookingTimeException("endTime must be after startTime");
        }
        User user = currentUser(authentication);
        Space space = spaceRepository.findById(request.spaceId())
                .orElseThrow(() -> new SpaceNotFoundException("Space not found"));
        if (space.getStatus() != SpaceStatus.AVAILABLE) {
            throw new SpaceUnavailableException("Space is not available");
        }
        boolean overlaps = bookingRepository.existsBySpaceIdAndStatusAndStartTimeLessThanAndEndTimeGreaterThan(
                request.spaceId(), BookingStatus.CONFIRMED, request.endTime(), request.startTime());
        if (overlaps) {
            throw new BookingOverlapException("Space already has a confirmed booking in this time range");
        }
        return BookingResponse.from(bookingRepository.save(
                new Booking(user, space, request.startTime(), request.endTime())));
    }

    public Page<BookingResponse> myBookings(String status, Pageable pageable, Authentication authentication) {
        User user = currentUser(authentication);
        BookingStatus bookingStatus = parseStatus(status);
        Page<Booking> bookings = bookingStatus == null
                ? bookingRepository.findByUserId(user.getId(), pageable)
                : bookingRepository.findByUserIdAndStatus(user.getId(), bookingStatus, pageable);
        return bookings.map(BookingResponse::from);
    }

    private User currentUser(Authentication authentication) {
        return userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new IllegalStateException("Authenticated user was not found"));
    }

    private BookingStatus parseStatus(String status) {
        if (status == null || status.isBlank() || status.equalsIgnoreCase("all")) {
            return null;
        }
        return BookingStatus.valueOf(status.toUpperCase());
    }
}
