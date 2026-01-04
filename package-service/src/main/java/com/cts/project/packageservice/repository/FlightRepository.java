package com.cts.project.packageservice.repository;

import com.cts.project.packageservice.model.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalTime;
import java.util.List;

@Repository
public interface FlightRepository extends JpaRepository<Flight, Long> {
    List<Flight> findByDepartureCityAndDestinationCityAndDepartureTime(
            String departureCity, String destinationCity, LocalTime departureTime);
    List<Flight> findByDepartureCityAndDestinationCity(String departureCity, String destinationCity);
}

