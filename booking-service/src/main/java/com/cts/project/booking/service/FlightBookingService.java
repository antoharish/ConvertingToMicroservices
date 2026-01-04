package com.cts.project.booking.service;

import com.cts.project.booking.client.PackageServiceClient;
import com.cts.project.booking.client.PaymentServiceClient;
import com.cts.project.booking.client.UserServiceClient;
import com.cts.project.booking.dto.PaymentRequest;
import com.cts.project.booking.dto.PaymentResponse;
import com.cts.project.booking.model.FlightBooking;
import com.cts.project.booking.repository.FlightBookingRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Transactional
@Service
public class FlightBookingService {

    @Autowired
    private FlightBookingRepository flightBookingRepository;

    @Autowired
    private UserServiceClient userServiceClient;

    @Autowired
    private PackageServiceClient packageServiceClient;

    @Autowired
    private PaymentServiceClient paymentServiceClient;

    public PaymentResponse bookFlight(Long userId, String email, Long flightId, LocalDate flightDate, int quantity) {
        // Validate user exists
        try {
            userServiceClient.getUserById(Math.toIntExact(userId));
        } catch (Exception e) {
            throw new RuntimeException("User not found");
        }

        // Validate flight exists and get flight details
        Object flightObj = packageServiceClient.getFlightById(flightId);
        if (flightObj == null) {
            throw new RuntimeException("Flight not found");
        }

        // Create booking
        FlightBooking booking = new FlightBooking();
        booking.setUserId(Math.toIntExact(userId));
        booking.setEmailId(email);
        booking.setFlightId(flightId);
        booking.setFlightDate(flightDate);
        booking.setQuantity(quantity);
        booking.setStatus("Pending");
        booking.setBookingDate(LocalDate.now());

        // Calculate total price (simplified - would need flight price from package-service)
        int totalPrice = 1000 * quantity; // Placeholder
        booking.setTotalPrice(totalPrice);

        FlightBooking savedBooking = flightBookingRepository.save(booking);

        // Create payment request
        PaymentRequest paymentRequest = new PaymentRequest();
        paymentRequest.setName("Flight Booking");
        paymentRequest.setAmount((long) totalPrice * 100);
        paymentRequest.setCurrency("INR");
        paymentRequest.setUserId(userId);
        paymentRequest.setPaymentType("FLIGHT");
        paymentRequest.setBookingId(savedBooking.getBookingId());
        paymentRequest.setQuantity(quantity);

        // Call payment service
        return paymentServiceClient.createPayment(paymentRequest);
    }

    public List<FlightBooking> getAllBookings() {
        return flightBookingRepository.findAll();
    }

    public FlightBooking getBookingById(Long id) {
        return flightBookingRepository.findById(id).orElse(null);
    }

    public FlightBooking updateBooking(Long id, FlightBooking updatedBooking) {
        Optional<FlightBooking> existingBookingOpt = flightBookingRepository.findById(id);
        if (existingBookingOpt.isPresent()) {
            FlightBooking booking = existingBookingOpt.get();
            booking.setUserId(updatedBooking.getUserId());
            booking.setEmailId(updatedBooking.getEmailId());
            booking.setFlightId(updatedBooking.getFlightId());
            booking.setFlightDate(updatedBooking.getFlightDate());
            booking.setQuantity(updatedBooking.getQuantity());
            booking.setTotalPrice(updatedBooking.getTotalPrice());
            return flightBookingRepository.save(booking);
        }
        return null;
    }

    public boolean deleteBooking(Long id) {
        Optional<FlightBooking> booking = flightBookingRepository.findById(id);
        if (booking.isPresent()) {
            flightBookingRepository.deleteById(id);
            return true;
        }
        return false;
    }
}

