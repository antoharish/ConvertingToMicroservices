package com.cts.project.payment.controller;

import com.cts.project.payment.dto.PaymentRequest;
import com.cts.project.payment.dto.PaymentResponse;
import com.cts.project.payment.model.Payment;
import com.cts.project.payment.model.PaymentType;
import com.cts.project.payment.service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/create")
    public ResponseEntity<?> createPayment(@RequestBody PaymentRequest paymentRequest) {
        try {
            // Validate required fields
            if (paymentRequest.getUserId() == null) {
                return ResponseEntity.badRequest().body("User ID is required");
            }
            if (paymentRequest.getPaymentType() == null || paymentRequest.getPaymentType().isEmpty()) {
                return ResponseEntity.badRequest().body("Payment type is required");
            }
            if (paymentRequest.getBookingId() == null) {
                return ResponseEntity.badRequest().body("Booking ID is required");
            }
            
            PaymentResponse response = paymentService.createPayment(
                    paymentRequest,
                    paymentRequest.getUserId(),
                    PaymentType.valueOf(paymentRequest.getPaymentType()),
                    paymentRequest.getBookingId(),
                    paymentRequest.getQuantity()
            );
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body("Invalid payment type: " + e.getMessage());
        } catch (RuntimeException e) {
            return ResponseEntity.status(500).body("Payment creation failed: " + e.getMessage());
        }
    }

    @PostMapping("/session")
    public ResponseEntity<PaymentResponse> createPaymentSession(@RequestParam Long userId,
                                                                @RequestParam Long bookingId,
                                                                @RequestParam int quantity,
                                                                @RequestParam PaymentType paymentType,
                                                                @RequestBody PaymentRequest paymentRequest) {
        PaymentResponse response = paymentService.createPayment(paymentRequest, userId, paymentType, bookingId, quantity);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/session/{sessionId}")
    public ResponseEntity<Payment> getPaymentBySessionId(@PathVariable String sessionId) {
        Payment payment = paymentService.getPaymentBySessionId(sessionId);
        return ResponseEntity.ok(payment);
    }
}


