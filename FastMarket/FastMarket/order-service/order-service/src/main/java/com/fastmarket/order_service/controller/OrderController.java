package com.fastmarket.order_service.controller;

import com.fastmarket.order_service.entity.Order;
import com.fastmarket.order_service.service.OrderService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public Order guardar(@RequestBody Order order) {
        return service.guardar(order);
    }

    @GetMapping
    public List<Order> listar() {
        return service.listar();
    }
}