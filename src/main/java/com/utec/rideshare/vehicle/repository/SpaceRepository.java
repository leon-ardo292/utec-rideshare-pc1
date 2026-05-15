package com.utec.rideshare.vehicle.repository;

import com.utec.rideshare.vehicle.domain.Space;
import com.utec.rideshare.vehicle.domain.SpaceStatus;
import com.utec.rideshare.vehicle.domain.SpaceType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpaceRepository extends JpaRepository<Space, Long> {
    Page<Space> findByStatus(SpaceStatus status, Pageable pageable);

    Page<Space> findByStatusAndType(SpaceStatus status, SpaceType type, Pageable pageable);

    Page<Space> findByStatusAndCapacityGreaterThanEqual(SpaceStatus status, Integer minCapacity, Pageable pageable);

    Page<Space> findByStatusAndTypeAndCapacityGreaterThanEqual(
            SpaceStatus status, SpaceType type, Integer minCapacity, Pageable pageable);
}
