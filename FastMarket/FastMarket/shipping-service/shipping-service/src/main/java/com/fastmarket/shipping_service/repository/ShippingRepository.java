package com.fastmarket.shipping_service.repository;

import com.fastmarket.shipping_service.entity.Shipping;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ShippingRepository extends JpaRepository<Shipping, Long> {

    List<Shipping> findByEstadoEnvio(
            String estadoEnvio);
}