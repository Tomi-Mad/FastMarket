package com.fastmarket.shipping_service.service;

import com.fastmarket.shipping_service.entity.Shipping;
import com.fastmarket.shipping_service.repository.ShippingRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ShippingService {

    private final ShippingRepository repository;

    public ShippingService(ShippingRepository repository) {
        this.repository = repository;
    }

    public Shipping guardar(Shipping shipping) {
        return repository.save(shipping);
    }

    public List<Shipping> listar() {
        return repository.findAll();
    }
}