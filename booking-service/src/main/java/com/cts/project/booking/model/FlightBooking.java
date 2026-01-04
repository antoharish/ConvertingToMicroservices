package com.cts.project.booking.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FlightBooking implements Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long BookingId;

    @Column(name = "user_id", nullable = false)
    private Integer userId; // Store as Integer, not entity reference

    @Column(name = "flight_id", nullable = false)
    private Long flightId; // Store as Long, not entity reference

    private LocalDate bookingDate;
    private int quantity;
    private String emailId;

    private LocalDate flightDate;

    private int TotalPrice;

    private String status;
}

