package com.fastmarket.analytics_service.controller;

import com.fastmarket.analytics_service.entity.Analytics;
import com.fastmarket.analytics_service.service.AnalyticsService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(
        name = "Analytics Controller",
        description = "Operaciones relacionadas con reportes y estadísticas"
)

@RestController
@RequestMapping("/analytics")
public class AnalyticsController {

    private final AnalyticsService service;

    public AnalyticsController(AnalyticsService service) {
        this.service = service;
    }

    @Operation(
            summary = "Guardar reporte",
            description = "Registra un nuevo reporte analítico"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Reporte registrado correctamente"
            )
    })
    @PostMapping
    public Analytics guardar(
            @RequestBody Analytics analytics) {

        return service.guardar(analytics);
    }

    @Operation(
            summary = "Listar reportes",
            description = "Obtiene todos los reportes registrados"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Reportes obtenidos correctamente"
            )
    })
    @GetMapping
    public List<Analytics> listar() {

        return service.listar();
    }

    @GetMapping("/{id}")
    public Analytics obtenerPorId(
            @PathVariable Long id) {

        return service.obtenerPorId(id);
    }

    @PutMapping("/{id}")
    public Analytics actualizar(
            @PathVariable Long id,
            @RequestBody Analytics analytics) {

        return service.actualizar(
                id,
                analytics
        );
    }

    @DeleteMapping("/{id}")
    public void eliminar(
            @PathVariable Long id) {

        service.eliminar(id);
    }
}