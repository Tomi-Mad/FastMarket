package com.fastmarket.cart_service.controller;

import com.fastmarket.cart_service.entity.Cart;
import com.fastmarket.cart_service.service.CartService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(
        name = "Cart Controller",
        description = "Operaciones relacionadas con el carrito"
)

@RestController
@RequestMapping("/cart")
public class CartController {

    private final CartService service;

    public CartController(CartService service) {
        this.service = service;
    }

    @Operation(
            summary = "Guardar carrito",
            description = "Agrega productos al carrito"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Carrito registrado correctamente"
            )
    })
    @PostMapping
    public Cart guardar(
            @RequestBody Cart cart) {

        return service.guardar(cart);
    }

    @Operation(
            summary = "Listar carritos",
            description = "Obtiene todos los carritos registrados"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Carritos obtenidos correctamente"
            )
    })
    @GetMapping
    public List<Cart> listar() {

        return service.listar();
    }

    @GetMapping("/{id}")
    public Cart obtenerPorId(
            @PathVariable Long id) {

        return service.obtenerPorId(id);
    }

    @PutMapping("/{id}")
    public Cart actualizar(
            @PathVariable Long id,
            @RequestBody Cart cart) {

        return service.actualizar(
                id,
                cart
        );
    }

    @DeleteMapping("/{id}")
    public void eliminar(
            @PathVariable Long id) {

        service.eliminar(id);
    }
}