package com.cts.project.booking.client;

import com.cts.project.booking.dto.PaymentRequest;
import com.cts.project.booking.dto.PaymentResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "payment-service")
public interface PaymentServiceClient {

    @PostMapping("/api/payments/create")
    PaymentResponse createPayment(@RequestBody PaymentRequest paymentRequest);
}

