package com.fastmarket.review_service.dto;

import lombok.Data;

@Data
public class ReviewRequest {
    private Long userId;
    private Long productId;
    private Integer puntuacion;
    private String comentario;
}