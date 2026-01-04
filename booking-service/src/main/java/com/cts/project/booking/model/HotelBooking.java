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
@Table(name = "hotel_booking")
public class HotelBooking implements Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long BookingId;

    @Column(name = "user_id", nullable = false)
    private Integer userId; // Store as Integer, not entity reference

    @Column(name = "email", nullable = false)
    private String email;

    @Column(name = "hotel_id", nullable = false)
    private Long hotelId; // Store as Long, not entity reference

    @Column(name = "booking_date", nullable = false)
    private LocalDate bookingDate;

    @Column(name = "quantity", nullable = false)
    private int quantity;

    private double totalPrice;

    private String status;
}

