package com.fastmarket.product_service.dto;

import lombok.Data;

@Data
public class ProductRequest {
    private String nombre;
    private Double precio;
    private Integer stock;
}