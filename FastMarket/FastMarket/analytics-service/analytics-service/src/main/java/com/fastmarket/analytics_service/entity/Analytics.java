package com.fastmarket.analytics_service.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "analytics")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Analytics {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tipoReporte;
    private Integer totalVentas;
    private Double ingresosTotales;
    private String fechaGeneracion;
}