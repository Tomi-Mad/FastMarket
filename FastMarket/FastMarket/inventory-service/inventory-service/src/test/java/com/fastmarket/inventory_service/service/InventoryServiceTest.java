package com.fastmarket.inventory_service.service;

import com.fastmarket.inventory_service.entity.Inventory;
import com.fastmarket.inventory_service.repository.InventoryRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class InventoryServiceTest {

    @Mock
    private InventoryRepository repository;

    @InjectMocks
    private InventoryService service;

    @Test
    void guardarInventory() {

        Inventory inventory = new Inventory();
        inventory.setProductId(1L);
        inventory.setStockDisponible(20);
        inventory.setUbicacion("Bodega A");

        when(repository.save(inventory))
                .thenReturn(inventory);

        Inventory resultado =
                service.guardar(inventory);

        assertEquals(1L,
                resultado.getProductId());

        assertEquals(20,
                resultado.getStockDisponible());

        assertEquals("Bodega A",
                resultado.getUbicacion());
    }

    @Test
    void obtenerInventoryPorId() {

        Inventory inventory = new Inventory();
        inventory.setProductId(1L);
        inventory.setStockDisponible(20);
        inventory.setUbicacion("Bodega A");

        when(repository.findById(1L))
                .thenReturn(Optional.of(inventory));

        Inventory resultado =
                service.obtenerPorId(1L);

        assertEquals(1L,
                resultado.getProductId());

        assertEquals(20,
                resultado.getStockDisponible());

        assertEquals("Bodega A",
                resultado.getUbicacion());
    }

    @Test
    void actualizarInventory() {

        Inventory existente = new Inventory();
        existente.setProductId(1L);
        existente.setStockDisponible(20);
        existente.setUbicacion("Bodega A");

        Inventory actualizado = new Inventory();
        actualizado.setProductId(2L);
        actualizado.setStockDisponible(50);
        actualizado.setUbicacion("Bodega B");

        when(repository.findById(1L))
                .thenReturn(Optional.of(existente));

        when(repository.save(existente))
                .thenReturn(existente);

        Inventory resultado =
                service.actualizar(
                        1L,
                        actualizado);

        assertEquals(2L,
                resultado.getProductId());

        assertEquals(50,
                resultado.getStockDisponible());

        assertEquals("Bodega B",
                resultado.getUbicacion());
    }
}