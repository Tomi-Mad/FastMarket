package com.fastmarket.inventory_service.dto;

import lombok.Data;

@Data
public class InventoryRequest {
    private Long productId;
    private Integer stockDisponible;
    private String ubicacion;
}