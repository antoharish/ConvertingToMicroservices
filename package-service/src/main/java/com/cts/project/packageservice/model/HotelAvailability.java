package com.cts.project.packageservice.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
public class HotelAvailability {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;

    private Integer capacity;

    @ManyToOne()
    @JoinColumn(name = "hotel_id")
    private Hotel hotel;

    private String location;

    public String getHotelLocation() {
        if (this.hotel != null) {
            return this.hotel.getLocation();
        }
        return null;
    }
}

