package com.fastmarket.shipping_service.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "shipping")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Shipping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long orderId;
    private String direccionEntrega;
    private String empresaTransporte;
    private String estadoEnvio;
}