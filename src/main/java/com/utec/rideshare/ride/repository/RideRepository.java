package com.utec.rideshare.ride.repository;

import com.utec.rideshare.ride.domain.Ride;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RideRepository extends JpaRepository<Ride, Long> {
}
