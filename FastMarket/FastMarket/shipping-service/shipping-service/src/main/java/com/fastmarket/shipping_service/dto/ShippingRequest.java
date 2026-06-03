package com.fastmarket.shipping_service.dto;

import lombok.Data;

@Data
public class ShippingRequest {
    private Long orderId;
    private String direccionEntrega;
    private String empresaTransporte;
    private String estadoEnvio;
}