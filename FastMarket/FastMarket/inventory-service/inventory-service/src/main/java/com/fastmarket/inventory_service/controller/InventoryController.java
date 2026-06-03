package com.fastmarket.inventory_service.controller;

import com.fastmarket.inventory_service.entity.Inventory;
import com.fastmarket.inventory_service.service.InventoryService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryService service;

    public InventoryController(InventoryService service) {
        this.service = service;
    }

    @PostMapping
    public Inventory guardar(@RequestBody Inventory inventory) {
        return service.guardar(inventory);
    }

    @GetMapping
    public List<Inventory> listar() {
        return service.listar();
    }
}