package com.fastmarket.shipping_service.controller;

import com.fastmarket.shipping_service.entity.Shipping;
import com.fastmarket.shipping_service.service.ShippingService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/shipping")
public class ShippingController {

    private final ShippingService service;

    public ShippingController(ShippingService service) {
        this.service = service;
    }

    @PostMapping
    public Shipping guardar(@RequestBody Shipping shipping) {
        return service.guardar(shipping);
    }

    @GetMapping
    public List<Shipping> listar() {
        return service.listar();
    }
}