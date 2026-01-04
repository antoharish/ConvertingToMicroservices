package com.cts.project.booking.dto;

import lombok.Data;

@Data
public class PaymentRequest {
    private String name;
    private Long amount;
    private String currency;
    private Long userId;
    private String paymentType;
    private Long bookingId;
    private int quantity;
}

