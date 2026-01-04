package com.cts.project.booking.controller;

import com.cts.project.booking.dto.PaymentResponse;
import com.cts.project.booking.service.PackageBookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/packageBookings")
public class PackageBookingController {

    @Autowired
    private PackageBookingService packageBookingService;

    @PostMapping
    public ResponseEntity<?> bookItinerary(@RequestParam Long userId,
                                          @RequestParam String email,
                                          @RequestParam Long itineraryId,
                                          @RequestParam String bookingDate,
                                          @RequestParam int quantity) {
        try {
            LocalDate date = LocalDate.parse(bookingDate);
            PaymentResponse booking = packageBookingService.bookItinerary(userId, email, itineraryId, date, quantity);
            return ResponseEntity.ok(booking);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}

