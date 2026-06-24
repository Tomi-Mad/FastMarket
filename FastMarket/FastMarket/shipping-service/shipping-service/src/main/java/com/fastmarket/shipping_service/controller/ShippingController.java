package com.fastmarket.shipping_service.controller;

import com.fastmarket.shipping_service.entity.Shipping;
import com.fastmarket.shipping_service.service.ShippingService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(
        name = "Shipping Controller",
        description = "Operaciones relacionadas con los envios"
)

@RestController
@RequestMapping("/shipping")
public class ShippingController {

    private final ShippingService service;

    public ShippingController(ShippingService service) {
        this.service = service;
    }

    @Operation(
            summary = "Guardar envío",
            description = "Registra un nuevo envío"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Envío registrado correctamente"
            )
    })
    @PostMapping
    public Shipping guardar(
            @RequestBody Shipping shipping) {

        return service.guardar(shipping);
    }

    @Operation(
            summary = "Listar envíos",
            description = "Obtiene todos los envíos registrados"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Envíos obtenidos correctamente"
            )
    })
    @GetMapping
    public List<Shipping> listar() {

        return service.listar();
    }

    @GetMapping("/estado/{estadoEnvio}")
    public List<Shipping> buscarPorEstado(
            @PathVariable String estadoEnvio) {

        return service.buscarPorEstado(
                estadoEnvio
        );
    }

    @GetMapping("/{id}")
    public Shipping obtenerPorId(
            @PathVariable Long id) {

        return service.obtenerPorId(id);
    }

    @PutMapping("/{id}")
    public Shipping actualizar(
            @PathVariable Long id,
            @RequestBody Shipping shipping) {

        return service.actualizar(
                id,
                shipping
        );
    }

    @DeleteMapping("/{id}")
    public void eliminar(
            @PathVariable Long id) {

        service.eliminar(id);
    }
}