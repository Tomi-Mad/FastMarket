package com.fastmarket.product_service.service;

import com.fastmarket.product_service.entity.Product;
import com.fastmarket.product_service.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public Product guardar(Product product) {
        return repository.save(product);
    }

    public List<Product> listar() {
        return repository.findAll();
    }

    public Product buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }
}