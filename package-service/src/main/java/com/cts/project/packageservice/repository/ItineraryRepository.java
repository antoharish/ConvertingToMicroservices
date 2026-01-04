package com.cts.project.packageservice.repository;

import com.cts.project.packageservice.model.Itinerary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ItineraryRepository extends JpaRepository<Itinerary, Long> {
    List<Itinerary> findByTravelPackageId(Long travelPackageId);
}