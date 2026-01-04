package com.cts.project.packageservice.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(name = "hotel")
public class Hotel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "hotel_id")
    private Long hotelId;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "location", nullable = false)
    private String location;

    @Column(name = "roomsAvailable", nullable = false)
    private int roomsAvailable;

    @Column(name = "rating", nullable = false)
    private double rating;

    @Column(name = "pricePerNight", nullable = false)
    private double pricePerNight;

    @OneToMany(mappedBy = "hotel", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<HotelAvailability> availabilityList = new ArrayList<>();
}

