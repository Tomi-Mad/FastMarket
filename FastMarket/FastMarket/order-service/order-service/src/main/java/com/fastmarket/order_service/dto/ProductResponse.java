package com.fastmarket.order_service.dto;

import lombok.Data;

@Data
public class ProductResponse {

    private Long id;
    private String nombre;
    private Double precio;
    private Integer stock;
}