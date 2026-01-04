package com.cts.project.payment.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentRequest {
    private String name;
    private long amount;
    private String currency;
    private Long userId;
    private String paymentType;
    private Long bookingId;
    private int quantity;
}


