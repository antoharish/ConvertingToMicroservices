package com.cts.project.packageservice.controller;

import com.cts.project.packageservice.model.Itinerary;
import com.cts.project.packageservice.service.ItineraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/packages/itineraries")
public class ItineraryController {

    @Autowired
    private ItineraryService itineraryService;

    @GetMapping
    public List<Itinerary> getAllItineraries() {
        return itineraryService.getAllItineraries();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Itinerary> getItineraryById(@PathVariable Long id) {
        Optional<Itinerary> itinerary = itineraryService.getItineraryById(id);
        return itinerary.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/package/{travelPackageId}")
    public List<Itinerary> getItinerariesByTravelPackageId(@PathVariable Long travelPackageId) {
        return itineraryService.getItinerariesByTravelPackageId(travelPackageId);
    }

    @PostMapping("/package/{travelPackageId}")
    public ResponseEntity<Itinerary> createItinerary(@RequestBody Itinerary itinerary, @PathVariable Long travelPackageId) {
        Itinerary createdItinerary = itineraryService.createItinerary(itinerary, travelPackageId);
        if (createdItinerary != null) {
            return ResponseEntity.status(HttpStatus.CREATED).body(createdItinerary);
        }
        return ResponseEntity.badRequest().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItinerary(@PathVariable Long id) {
        itineraryService.deleteItinerary(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{itineraryId}/activities/{activityId}")
    public ResponseEntity<Itinerary> addActivityToItinerary(@PathVariable Long itineraryId, @PathVariable Long activityId) {
        Itinerary updatedItinerary = itineraryService.addActivityToItinerary(itineraryId, activityId);
        if (updatedItinerary != null) {
            return ResponseEntity.ok(updatedItinerary);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{itineraryId}/activities/{activityId}")
    public ResponseEntity<Itinerary> removeActivityFromItinerary(@PathVariable Long itineraryId, @PathVariable Long activityId) {
        Itinerary updatedItinerary = itineraryService.removeActivityFromItinerary(itineraryId, activityId);
        if (updatedItinerary != null) {
            return ResponseEntity.ok(updatedItinerary);
        }
        return ResponseEntity.notFound().build();
    }
}