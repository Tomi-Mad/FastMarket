package com.fastmarket.inventory_service.service;

import com.fastmarket.inventory_service.entity.Inventory;
import com.fastmarket.inventory_service.repository.InventoryRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class InventoryService {

    private final InventoryRepository repository;

    public InventoryService(InventoryRepository repository) {
        this.repository = repository;
    }

    public Inventory guardar(Inventory inventory) {
        return repository.save(inventory);
    }

    public List<Inventory> listar() {
        return repository.findAll();
    }
}