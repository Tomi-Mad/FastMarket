package com.fastmarket.order_service.controller;

import com.fastmarket.order_service.entity.Order;
import com.fastmarket.order_service.service.OrderService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(
        name = "Order Controller",
        description = "Operaciones relacionadas con las ordenes"
)

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @Operation(
            summary = "Guardar pedido",
            description = "Registra un nuevo pedido"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Pedido registrado correctamente"
            )
    })
    @PostMapping
    public Order guardar(
            @RequestBody Order order) {

        return service.guardar(order);
    }

    @Operation(
            summary = "Listar pedidos",
            description = "Obtiene todos los pedidos registrados"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Pedidos obtenidos correctamente"
            )
    })
    @GetMapping
    public List<Order> listar() {

        return service.listar();
    }

    @GetMapping("/{id}")
    public Order obtenerPorId(
            @PathVariable Long id) {

        return service.obtenerPorId(id);
    }

    @PutMapping("/{id}")
    public Order actualizar(
            @PathVariable Long id,
            @RequestBody Order order) {

        return service.actualizar(
                id,
                order
        );
    }

    @DeleteMapping("/{id}")
    public void eliminar(
            @PathVariable Long id) {

        service.eliminar(id);
    }
}