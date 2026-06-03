package com.fastmarket.payment_service.dto;

import lombok.Data;

@Data
public class PaymentRequest {
    private Long orderId;
    private Double monto;
    private String estado;
}