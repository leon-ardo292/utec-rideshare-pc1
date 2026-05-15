package com.utec.rideshare.booking.controller;

import com.utec.rideshare.booking.dto.BookingResponse;
import com.utec.rideshare.booking.dto.CreateBookingRequest;
import com.utec.rideshare.booking.service.BookingService;
import com.utec.rideshare.common.dto.PagedResponseDto;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BookingController {
    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/bookings")
    @ResponseStatus(HttpStatus.CREATED)
    public BookingResponse create(@Valid @RequestBody CreateBookingRequest request, Authentication authentication) {
        return bookingService.create(request, authentication);
    }

    @GetMapping("/my-bookings")
    public ResponseEntity<PagedResponseDto<BookingResponse>> myBookings(
            @RequestParam(defaultValue = "all") String status,
            @PageableDefault(page = 0, size = 10) Pageable pageable,
            Authentication authentication) {
        Page<BookingResponse> bookingsPage = bookingService.myBookings(status, pageable, authentication);
        return ResponseEntity.ok(new PagedResponseDto<>(bookingsPage));
    }
}
