package com.utec.rideshare.review.service;

import com.utec.rideshare.exception.ResourceNotFoundException;
import com.utec.rideshare.review.domain.Review;
import com.utec.rideshare.review.dto.CreateReviewRequest;
import com.utec.rideshare.review.dto.ReviewResponse;
import com.utec.rideshare.review.repository.ReviewRepository;
import com.utec.rideshare.ride.domain.Ride;
import com.utec.rideshare.ride.repository.RideRepository;
import com.utec.rideshare.user.domain.User;
import com.utec.rideshare.user.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ReviewService {
    private final ReviewRepository reviewRepository;
    private final RideRepository rideRepository;
    private final UserRepository userRepository;

    public ReviewService(
            ReviewRepository reviewRepository,
            RideRepository rideRepository,
            UserRepository userRepository) {
        this.reviewRepository = reviewRepository;
        this.rideRepository = rideRepository;
        this.userRepository = userRepository;
    }

    public ReviewResponse create(CreateReviewRequest request) {
        Ride ride = rideRepository.findById(request.rideId())
                .orElseThrow(() -> new ResourceNotFoundException("Ride not found"));
        User reviewer = userRepository.findById(request.reviewerId())
                .orElseThrow(() -> new ResourceNotFoundException("Reviewer not found"));
        return toResponse(reviewRepository.save(
                new Review(ride, reviewer, request.rating(), request.comment())));
    }

    public Page<ReviewResponse> list(Pageable pageable) {
        return reviewRepository.findAll(pageable).map(this::toResponse);
    }

    public ReviewResponse findById(Long id) {
        return reviewRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Review not found"));
    }

    private ReviewResponse toResponse(Review review) {
        ReviewResponse response = new ReviewResponse();
        response.setId(review.getId());
        response.setRideId(review.getRide().getId());
        response.setReviewerId(review.getReviewer().getId());
        response.setRating(review.getRating());
        response.setComment(review.getComment());
        response.setCreatedAt(review.getCreatedAt());
        return response;
    }
}
