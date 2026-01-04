package com.cts.project.payment.service;

import com.cts.project.payment.dto.PaymentRequest;
import com.cts.project.payment.dto.PaymentResponse;
import com.cts.project.payment.model.Payment;
import com.cts.project.payment.model.PaymentType;
import com.cts.project.payment.repository.PaymentRepository;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class PaymentService {

    @Value("${stripe.secretKey}")
    private String secretKey;

    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public static final Map<String, Double> TAX_RATES = Map.of(
            "INR", 0.18,
            "USD", 0.07,
            "EUR", 0.20,
            "JPY", 0.10
    );

    public PaymentResponse createPayment(PaymentRequest paymentRequest, Long userId, PaymentType paymentType, Long bookingId, int quantity) {
        // Validate Stripe key
        if (secretKey == null || secretKey.isEmpty() || secretKey.contains("your_stripe_secret_key")) {
            throw new RuntimeException("Stripe secret key is not configured. Please set stripe.secretKey in application.yml");
        }
        
        Stripe.apiKey = secretKey;

        long beforeTaxAmount = paymentRequest.getAmount();
        String currency = paymentRequest.getCurrency() == null ? "INR" : paymentRequest.getCurrency();
        double taxRate = TAX_RATES.getOrDefault(currency, 0.0);
        long taxAmount = (long) (beforeTaxAmount * taxRate);
        long totalAmount = beforeTaxAmount + taxAmount;
        paymentRequest.setAmount(totalAmount);

        SessionCreateParams.LineItem.PriceData.ProductData productData =
                SessionCreateParams.LineItem.PriceData.ProductData.builder()
                        .setName(paymentRequest.getName())
                        .setDescription("Amount: " + beforeTaxAmount * 0.01 + " with Tax " + taxRate * 100 + "% = " + totalAmount * 0.01)
                        .build();

        SessionCreateParams.LineItem.PriceData priceData =
                SessionCreateParams.LineItem.PriceData.builder()
                        .setCurrency(currency)
                        .setUnitAmount(totalAmount)
                        .setProductData(productData)
                        .build();

        SessionCreateParams.LineItem lineItem =
                SessionCreateParams.LineItem.builder()
                        .setQuantity((long) quantity)
                        .setPriceData(priceData)
                        .build();

        SessionCreateParams params = SessionCreateParams.builder()
                .setMode(SessionCreateParams.Mode.PAYMENT)
                .setSuccessUrl("http://localhost:4200/payment-success")
                .setCancelUrl("http://localhost:4200/payment-cancel")
                .addLineItem(lineItem)
                .putMetadata("paymentType", paymentType.toString())
                .putMetadata("bookingId", bookingId.toString())
                .build();

        try {
            Session session = Session.create(params);

            Payment payment = new Payment();
            payment.setUserId(userId);
            payment.setAmount(totalAmount);
            payment.setStatus("Processed");
            payment.setPaymentMethod("Stripe");
            payment.setSessionId(session.getId());
            payment.setSessionUrl(session.getUrl());
            payment.setPaymentType(paymentType);
            payment.setBookingId(bookingId);

            paymentRepository.save(payment);

            return PaymentResponse.builder()
                    .status(true)
                    .message("Payment session created successfully")
                    .sessionId(session.getId())
                    .sessionUrl(session.getUrl())
                    .build();
        } catch (StripeException e) {
            throw new RuntimeException("Failed to create payment session: " + e.getMessage());
        }
    }

    public Payment getPaymentBySessionId(String sessionId) {
        return paymentRepository.findBySessionId(sessionId)
                .orElseThrow(() -> new RuntimeException("Payment not found with session ID: " + sessionId));
    }
}


