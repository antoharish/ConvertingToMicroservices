package com.cts.project.packageservice.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Activity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;

    @ManyToOne
    @JoinColumn(name = "travel_package_id")
    @JsonBackReference(value = "package-activities")
    private TravelPackage travelPackage;

    @ManyToOne
    @JoinColumn(name = "itinerary_id")
    @JsonBackReference(value = "itinerary-activities")
    private Itinerary itinerary;

    public Activity() {
    }

    public Activity(String name, String description, TravelPackage travelPackage) {
        this.name = name;
        this.description = description;
        this.travelPackage = travelPackage;
    }

    public Activity(String name, String description, Itinerary itinerary) {
        this.name = name;
        this.description = description;
        this.itinerary = itinerary;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public TravelPackage getTravelPackage() {
        return travelPackage;
    }

    public void setTravelPackage(TravelPackage travelPackage) {
        this.travelPackage = travelPackage;
    }

    public Itinerary getItinerary() {
        return itinerary;
    }

    public void setItinerary(Itinerary itinerary) {
        this.itinerary = itinerary;
    }
}
