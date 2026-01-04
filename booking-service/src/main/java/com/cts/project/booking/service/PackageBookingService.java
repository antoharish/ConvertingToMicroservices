package com.cts.project.booking.service;

import com.cts.project.booking.client.PackageServiceClient;
import com.cts.project.booking.client.PaymentServiceClient;
import com.cts.project.booking.client.UserServiceClient;
import com.cts.project.booking.dto.PaymentRequest;
import com.cts.project.booking.dto.PaymentResponse;
import com.cts.project.booking.model.PackageBooking;
import com.cts.project.booking.repository.PackageBookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Optional;

@Service
public class PackageBookingService {

    @Autowired
    private PackageBookingRepository packageBookingRepository;

    @Autowired
    private UserServiceClient userServiceClient;

    @Autowired
    private PackageServiceClient packageServiceClient;

    @Autowired
    private PaymentServiceClient paymentServiceClient;

    public PaymentResponse bookItinerary(Long userId, String email, Long itineraryId, LocalDate bookingDate, int quantity) {
        // Validate user exists
        try {
            userServiceClient.getUserById(Math.toIntExact(userId));
        } catch (Exception e) {
            throw new RuntimeException("User not found");
        }

        // Validate itinerary exists
        Object itineraryObj = packageServiceClient.getItineraryById(itineraryId);
        if (itineraryObj == null) {
            throw new RuntimeException("Itinerary not found");
        }

        PackageBooking booking = new PackageBooking();
        booking.setUserId(Math.toIntExact(userId));
        booking.setEmail(email);
        booking.setItineraryId(itineraryId);
        booking.setQuantity(quantity);
        booking.setBookingDate(bookingDate);
        booking.setStatus("Pending");

        // Calculate total price (simplified - would need itinerary price from package-service)
        double totalPrice = 5000.0; // Placeholder
        booking.setTotalPrice(totalPrice);

        PackageBooking savedBooking = packageBookingRepository.save(booking);

        PaymentRequest paymentRequest = new PaymentRequest();
        paymentRequest.setName("Itinerary Booking");
        paymentRequest.setAmount((long) totalPrice * 100);
        paymentRequest.setCurrency("INR");
        paymentRequest.setUserId(userId);
        paymentRequest.setPaymentType("ITINERARY");
        paymentRequest.setBookingId(savedBooking.getBookingId());
        paymentRequest.setQuantity(quantity);

        PaymentResponse paymentResponse = paymentServiceClient.createPayment(paymentRequest);

        if (paymentResponse.isStatus()) {
            // Decrement package count would be handled by package-service
        }

        return paymentResponse;
    }
}

