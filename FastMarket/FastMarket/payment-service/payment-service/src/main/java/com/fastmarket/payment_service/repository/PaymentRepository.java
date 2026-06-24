package com.fastmarket.payment_service.repository;

import com.fastmarket.payment_service.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    List<Payment> findByEstado(
            String estado);
}