package com.cts.project.booking.controller;

import com.cts.project.booking.model.HotelBooking;
import com.cts.project.booking.service.HotelBookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hotelBookings")
public class HotelBookingController {

    @Autowired
    private HotelBookingService hotelBookingService;

    @PostMapping
    public ResponseEntity<?> bookHotel(@RequestParam Long userId,
                                      @RequestParam String email,
                                      @RequestParam Long hotelId,
                                      @RequestParam String bookingDate,
                                      @RequestParam int quantity) {
        try {
            java.time.LocalDate date = java.time.LocalDate.parse(bookingDate);
            com.cts.project.booking.dto.PaymentResponse paymentResponse = hotelBookingService.bookHotel(userId, email, hotelId, date, quantity);
            return ResponseEntity.ok(paymentResponse);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public List<HotelBooking> getAllBookings() {
        return hotelBookingService.getAllBookings();
    }

    @GetMapping("/{id}")
    public ResponseEntity<HotelBooking> getBookingById(@PathVariable Long id) {
        HotelBooking booking = hotelBookingService.getBookingById(id);
        if (booking != null) {
            return ResponseEntity.ok(booking);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<HotelBooking> updateBooking(@PathVariable Long id, @RequestBody HotelBooking updatedBooking) {
        HotelBooking booking = hotelBookingService.updateBooking(id, updatedBooking);
        if (booking != null) {
            return ResponseEntity.ok(booking);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBooking(@PathVariable Long id) {
        boolean isDeleted = hotelBookingService.deleteBooking(id);
        if (isDeleted) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}

