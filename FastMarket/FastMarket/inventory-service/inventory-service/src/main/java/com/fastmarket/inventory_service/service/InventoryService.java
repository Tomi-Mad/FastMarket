package com.fastmarket.inventory_service.service;

import com.fastmarket.inventory_service.entity.Inventory;
import com.fastmarket.inventory_service.repository.InventoryRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class InventoryService {

    private static final Logger logger =
            LoggerFactory.getLogger(
                    InventoryService.class
            );

    private final InventoryRepository repository;

    public InventoryService(InventoryRepository repository) {
        this.repository = repository;
    }

    public Inventory guardar(Inventory inventory) {

        logger.info(
                "Guardando inventario del producto {}",
                inventory.getProductId()
        );

        return repository.save(inventory);
    }

    public List<Inventory> listar() {

        logger.info(
                "Listando inventarios"
        );

        return repository.findAll();
    }

    public Inventory obtenerPorId(Long id) {

        logger.info(
                "Buscando inventario con ID {}",
                id
        );

        return repository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException(
                                "Inventario no encontrado"
                        )
                );
    }

    public Inventory actualizar(
            Long id,
            Inventory inventoryActualizado) {

        Inventory inventory = repository.findById(id)
                .orElse(null);

        if (inventory != null) {

            inventory.setProductId(
                    inventoryActualizado.getProductId()
            );

            inventory.setStockDisponible(
                    inventoryActualizado.getStockDisponible()
            );

            inventory.setUbicacion(
                    inventoryActualizado.getUbicacion()
            );

            return repository.save(inventory);
        }

        return null;
    }

    public void eliminar(Long id) {

        logger.info(
                "Eliminando inventario {}",
                id
        );

        repository.deleteById(id);
    }
}