package com.fastmarket.inventory_service.controller;

import com.fastmarket.inventory_service.entity.Inventory;
import com.fastmarket.inventory_service.service.InventoryService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(
        name = "Inventory Controller",
        description = "Operaciones relacionadas con el inventario"
)

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryService service;

    public InventoryController(InventoryService service) {
        this.service = service;
    }

    @Operation(
            summary = "Guardar inventario",
            description = "Registra información del inventario"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Inventario registrado correctamente"
            )
    })
    @PostMapping
    public Inventory guardar(
            @RequestBody Inventory inventory) {

        return service.guardar(inventory);
    }

    @Operation(
            summary = "Listar inventario",
            description = "Obtiene todos los registros del inventario"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Inventario obtenido correctamente"
            )
    })
    @GetMapping
    public List<Inventory> listar() {

        return service.listar();
    }

    @GetMapping("/{id}")
    public Inventory obtenerPorId(
            @PathVariable Long id) {

        return service.obtenerPorId(id);
    }

    @PutMapping("/{id}")
    public Inventory actualizar(
            @PathVariable Long id,
            @RequestBody Inventory inventory) {

        return service.actualizar(
                id,
                inventory
        );
    }

    @DeleteMapping("/{id}")
    public void eliminar(
            @PathVariable Long id) {

        service.eliminar(id);
    }
}