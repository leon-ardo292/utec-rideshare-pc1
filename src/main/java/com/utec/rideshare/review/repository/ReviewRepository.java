package com.utec.rideshare.review.repository;

import com.utec.rideshare.review.domain.Review;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewRepository extends JpaRepository<Review, Long> {
}
