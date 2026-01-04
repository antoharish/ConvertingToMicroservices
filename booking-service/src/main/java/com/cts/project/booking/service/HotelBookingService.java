package com.cts.project.booking.service;

import com.cts.project.booking.client.PackageServiceClient;
import com.cts.project.booking.client.PaymentServiceClient;
import com.cts.project.booking.client.UserServiceClient;
import com.cts.project.booking.dto.PaymentRequest;
import com.cts.project.booking.dto.PaymentResponse;
import com.cts.project.booking.model.HotelBooking;
import com.cts.project.booking.repository.HotelBookingRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Transactional
@Service
public class HotelBookingService {

    @Autowired
    private HotelBookingRepository hotelBookingRepository;

    @Autowired
    private UserServiceClient userServiceClient;

    @Autowired
    private PackageServiceClient packageServiceClient;

    @Autowired
    private PaymentServiceClient paymentServiceClient;

    public PaymentResponse bookHotel(Long userId, String email, Long hotelId, LocalDate bookingDate, int quantity) {
        // Validate user exists
        try {
            userServiceClient.getUserById(Math.toIntExact(userId));
        } catch (Exception e) {
            throw new RuntimeException("User not found");
        }

        // Validate hotel exists
        try {
            Object hotelObj = packageServiceClient.getHotelById(hotelId);
            if (hotelObj == null) {
                throw new RuntimeException("Hotel not found with ID: " + hotelId + ". Please create the hotel first.");
            }
        } catch (Exception e) {
            throw new RuntimeException("Hotel not found with ID: " + hotelId + ". Please create the hotel first. Error: " + e.getMessage());
        }

        HotelBooking booking = new HotelBooking();
        booking.setUserId(Math.toIntExact(userId));
        booking.setEmail(email);
        booking.setHotelId(hotelId);
        booking.setBookingDate(bookingDate);
        booking.setQuantity(quantity);
        booking.setStatus("Pending");

        // Calculate total price (simplified - would need hotel price from package-service)
        double totalPrice = 1000.0 * quantity; // Placeholder
        booking.setTotalPrice(totalPrice);

        HotelBooking savedBooking = hotelBookingRepository.save(booking);

        PaymentRequest paymentRequest = new PaymentRequest();
        paymentRequest.setName("Hotel Booking");
        paymentRequest.setAmount((long) totalPrice * 100);
        paymentRequest.setCurrency("INR");
        paymentRequest.setUserId(userId);
        paymentRequest.setPaymentType("HOTEL");
        paymentRequest.setBookingId(savedBooking.getBookingId());
        paymentRequest.setQuantity(quantity);

        return paymentServiceClient.createPayment(paymentRequest);
    }

    public List<HotelBooking> getAllBookings() {
        return hotelBookingRepository.findAll();
    }

    public HotelBooking getBookingById(Long id) {
        return hotelBookingRepository.findById(id).orElse(null);
    }

    public HotelBooking updateBooking(Long id, HotelBooking updatedBooking) {
        Optional<HotelBooking> existingBookingOpt = hotelBookingRepository.findById(id);
        if (existingBookingOpt.isPresent()) {
            HotelBooking booking = existingBookingOpt.get();
            booking.setUserId(updatedBooking.getUserId());
            booking.setEmail(updatedBooking.getEmail());
            booking.setHotelId(updatedBooking.getHotelId());
            booking.setBookingDate(updatedBooking.getBookingDate());
            booking.setQuantity(updatedBooking.getQuantity());
            booking.setTotalPrice(updatedBooking.getTotalPrice());
            return hotelBookingRepository.save(booking);
        }
        return null;
    }

    public boolean deleteBooking(Long id) {
        Optional<HotelBooking> booking = hotelBookingRepository.findById(id);
        if (booking.isPresent()) {
            hotelBookingRepository.deleteById(id);
            return true;
        }
        return false;
    }
}

