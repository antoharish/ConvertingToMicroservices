package com.cts.project.booking.controller;

import com.cts.project.booking.dto.PaymentResponse;
import com.cts.project.booking.model.FlightBooking;
import com.cts.project.booking.service.FlightBookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/flightBookings")
public class FlightBookingController {

    @Autowired
    private FlightBookingService flightBookingService;

    @PostMapping
    public ResponseEntity<?> bookFlight(@RequestParam Long userId,
                                       @RequestParam String email,
                                       @RequestParam Long flightId,
                                       @RequestParam String flightDate,
                                       @RequestParam int quantity) {
        try {
            java.time.LocalDate date = java.time.LocalDate.parse(flightDate);
            com.cts.project.booking.dto.PaymentResponse paymentResponse = flightBookingService.bookFlight(userId, email, flightId, date, quantity);
            return ResponseEntity.ok(paymentResponse);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public List<FlightBooking> getAllFlightBookings() {
        return flightBookingService.getAllBookings();
    }

    @GetMapping("/{id}")
    public ResponseEntity<FlightBooking> getFlightBookingById(@PathVariable Long id) {
        FlightBooking flightBooking = flightBookingService.getBookingById(id);
        if (flightBooking != null) {
            return ResponseEntity.ok(flightBooking);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<FlightBooking> updateFlightBooking(@PathVariable Long id, @RequestBody FlightBooking flightBookingDetails) {
        FlightBooking updatedBooking = flightBookingService.updateBooking(id, flightBookingDetails);
        if (updatedBooking != null) {
            return ResponseEntity.ok(updatedBooking);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFlightBooking(@PathVariable Long id) {
        boolean isDeleted = flightBookingService.deleteBooking(id);
        if (isDeleted) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}

