package com.fastmarket.review_service.controller;

import com.fastmarket.review_service.entity.Review;
import com.fastmarket.review_service.service.ReviewService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(
        name = "Review Controller",
        description = "Operaciones relacionadas con reseñas"
)

@RestController
@RequestMapping("/reviews")
public class ReviewController {

    private final ReviewService service;

    public ReviewController(ReviewService service) {
        this.service = service;
    }

    @Operation(
            summary = "Guardar reseña",
            description = "Registra una nueva reseña"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Reseña registrada correctamente"
            )
    })
    @PostMapping
    public Review guardar(
            @RequestBody Review review) {

        return service.guardar(review);
    }

    @Operation(
            summary = "Listar reseñas",
            description = "Obtiene todas las reseñas registradas"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Reseñas obtenidas correctamente"
            )
    })
    @GetMapping
    public List<Review> listar() {

        return service.listar();
    }

    @GetMapping("/product/{productId}")
    public List<Review> buscarPorProducto(
            @PathVariable Long productId) {

        return service.buscarPorProducto(
                productId
        );
    }

    @GetMapping("/{id}")
    public Review obtenerPorId(
            @PathVariable Long id) {

        return service.obtenerPorId(id);
    }

    @PutMapping("/{id}")
    public Review actualizar(
            @PathVariable Long id,
            @RequestBody Review review) {

        return service.actualizar(
                id,
                review
        );
    }

    @DeleteMapping("/{id}")
    public void eliminar(
            @PathVariable Long id) {

        service.eliminar(id);
    }
}