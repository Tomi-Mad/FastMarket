package com.fastmarket.payment_service.controller;

import com.fastmarket.payment_service.entity.Payment;
import com.fastmarket.payment_service.service.PaymentService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @PostMapping
    public Payment guardar(@RequestBody Payment payment) {
        return service.guardar(payment);
    }

    @GetMapping
    public List<Payment> listar() {
        return service.listar();
    }
}