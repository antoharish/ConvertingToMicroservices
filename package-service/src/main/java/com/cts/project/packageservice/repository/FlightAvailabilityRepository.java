package com.cts.project.packageservice.repository;

import com.cts.project.packageservice.model.FlightAvailability;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface FlightAvailabilityRepository extends JpaRepository<FlightAvailability, Long> {
    List<FlightAvailability> findByFlightDepartureCityAndFlightDestinationCityAndDate(
            String departureCity, String destinationCity, LocalDate departureDate);

    void deleteByDateBefore(LocalDate date);
    Optional<FlightAvailability> findByFlightIdAndDate(Long flightId, LocalDate date);
}

