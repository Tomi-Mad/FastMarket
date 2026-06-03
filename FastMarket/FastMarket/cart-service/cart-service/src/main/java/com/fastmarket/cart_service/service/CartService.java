package com.fastmarket.cart_service.service;

import com.fastmarket.cart_service.entity.Cart;
import com.fastmarket.cart_service.repository.CartRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CartService {

    private final CartRepository repository;

    public CartService(CartRepository repository) {
        this.repository = repository;
    }

    public Cart guardar(Cart cart) {
        return repository.save(cart);
    }

    public List<Cart> listar() {
        return repository.findAll();
    }
}