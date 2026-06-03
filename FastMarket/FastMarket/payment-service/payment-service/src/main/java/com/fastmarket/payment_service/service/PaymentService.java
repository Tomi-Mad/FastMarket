package com.fastmarket.payment_service.service;

import com.fastmarket.payment_service.entity.Payment;
import com.fastmarket.payment_service.repository.PaymentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PaymentService {

    private final PaymentRepository repository;

    public PaymentService(PaymentRepository repository) {
        this.repository = repository;
    }

    public Payment guardar(Payment payment) {
        return repository.save(payment);
    }

    public List<Payment> listar() {
        return repository.findAll();
    }
}