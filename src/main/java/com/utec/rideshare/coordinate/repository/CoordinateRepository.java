package com.utec.rideshare.coordinate.repository;

import com.utec.rideshare.coordinate.domain.Coordinate;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CoordinateRepository extends JpaRepository<Coordinate, Long> {
}
