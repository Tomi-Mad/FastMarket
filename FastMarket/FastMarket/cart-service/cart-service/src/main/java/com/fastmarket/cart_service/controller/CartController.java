package com.fastmarket.cart_service.controller;

import com.fastmarket.cart_service.entity.Cart;
import com.fastmarket.cart_service.service.CartService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/cart")
public class CartController {

    private final CartService service;

    public CartController(CartService service) {
        this.service = service;
    }

    @PostMapping
    public Cart guardar(@RequestBody Cart cart) {
        return service.guardar(cart);
    }

    @GetMapping
    public List<Cart> listar() {
        return service.listar();
    }
}