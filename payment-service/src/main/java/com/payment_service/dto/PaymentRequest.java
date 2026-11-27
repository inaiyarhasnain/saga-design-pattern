package com.payment_service.dto;

import lombok.Getter;
import lombok.Setter;

@Getter@Setter
public class PaymentRequest {

    private Long orderId;
    private Double amount;
}