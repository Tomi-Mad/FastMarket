package com.fastmarket.product_service.controller;

import com.fastmarket.product_service.entity.Product;
import com.fastmarket.product_service.service.ProductService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

@Tag(
        name = "Product Controller",
        description = "Operaciones de productos"
)
@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @Operation(
            summary = "Guardar producto",
            description = "Registra un nuevo producto"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Producto registrado correctamente"
            )
    })
    @PostMapping
    public Product guardar(
            @Valid
            @RequestBody Product product) {

        return service.guardar(product);
    }

    @Operation(
            summary = "Listar productos",
            description = "Obtiene todos los productos registrados"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Productos obtenidos correctamente"
            )
    })
    @GetMapping
    public List<Product> listar() {

        return service.listar();
    }

    @GetMapping("/buscar/{nombre}")
    public List<Product> buscarPorNombre(
            @PathVariable String nombre) {

        return service.buscarPorNombre(
                nombre
        );
    }

    @GetMapping("/{id}")
    public Product obtenerPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Product actualizar(
            @PathVariable Long id,
            @Valid
            @RequestBody Product product) {

        return service.actualizar(
                id,
                product
        );
    }

    @DeleteMapping("/{id}")
    public void eliminar(
            @PathVariable Long id) {

        service.eliminar(id);
    }
}