package com.utec.rideshare.review.controller;

import com.utec.rideshare.common.dto.PagedResponseDto;
import com.utec.rideshare.review.dto.CreateReviewRequest;
import com.utec.rideshare.review.dto.ReviewResponse;
import com.utec.rideshare.review.service.ReviewService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/reviews")
public class ReviewController {
    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ReviewResponse create(@Valid @RequestBody CreateReviewRequest request) {
        return reviewService.create(request);
    }

    @GetMapping
    public ResponseEntity<PagedResponseDto<ReviewResponse>> list(
            @PageableDefault(page = 0, size = 10) Pageable pageable) {
        Page<ReviewResponse> reviewsPage = reviewService.list(pageable);
        return ResponseEntity.ok(new PagedResponseDto<>(reviewsPage));
    }

    @GetMapping("/{id}")
    public ReviewResponse findById(@PathVariable Long id) {
        return reviewService.findById(id);
    }
}
