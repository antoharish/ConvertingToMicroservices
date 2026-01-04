package com.cts.project.booking.repository;

import com.cts.project.booking.model.PackageBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PackageBookingRepository extends JpaRepository<PackageBooking, Long> {
}

