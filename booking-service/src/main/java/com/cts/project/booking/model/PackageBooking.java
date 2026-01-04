package com.cts.project.booking.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "package_booking")
public class PackageBooking implements Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long BookingId;

    @Column(name = "user_id", nullable = false)
    private Integer userId; // Store as Integer, not entity reference

    @Column(name = "email")
    private String email;

    private int quantity;

    @Column(name = "itinerary_id")
    private Long itineraryId;

    @Column(name = "booking_date", nullable = false)
    private LocalDate bookingDate;

    private double totalPrice;

    private String status;

    @Column(name = "package_id")
    private Long packageId; // Store as Long, not entity reference
}

