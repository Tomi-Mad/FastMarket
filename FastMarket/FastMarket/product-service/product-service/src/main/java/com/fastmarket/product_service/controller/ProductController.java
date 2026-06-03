package com.fastmarket.product_service.controller;

import com.fastmarket.product_service.entity.Product;
import com.fastmarket.product_service.service.ProductService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    public Product guardar(@Valid @RequestBody Product product) {
        return service.guardar(product);
    }

    @GetMapping
    public List<Product> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Product obtenerPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }
}