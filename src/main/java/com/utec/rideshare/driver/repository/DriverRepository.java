package com.utec.rideshare.driver.repository;

import com.utec.rideshare.driver.domain.Driver;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DriverRepository extends JpaRepository<Driver, Long> {
    boolean existsByLicenseNumber(String licenseNumber);

    boolean existsByUserId(Long userId);
}
