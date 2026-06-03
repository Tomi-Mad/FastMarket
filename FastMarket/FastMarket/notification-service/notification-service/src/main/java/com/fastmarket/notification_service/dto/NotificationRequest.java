package com.fastmarket.notification_service.dto;

import lombok.Data;

@Data
public class NotificationRequest {
    private Long userId;
    private String mensaje;
    private String tipo;
    private String estado;
}