package com.fastmarket.analytics_service.dto;

import lombok.Data;

@Data
public class AnalyticsRequest {
    private String tipoReporte;
    private Integer totalVentas;
    private Double ingresosTotales;
    private String fechaGeneracion;
}