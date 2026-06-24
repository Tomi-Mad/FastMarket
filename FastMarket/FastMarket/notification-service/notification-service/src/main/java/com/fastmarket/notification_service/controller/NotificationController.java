package com.fastmarket.notification_service.controller;

import com.fastmarket.notification_service.entity.Notification;
import com.fastmarket.notification_service.service.NotificationService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(
        name = "Notification Controller",
        description = "Operaciones relacionadas con las notificaciones"
)

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    private final NotificationService service;

    public NotificationController(NotificationService service) {
        this.service = service;
    }

    @Operation(
            summary = "Guardar notificación",
            description = "Registra una nueva notificación"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Notificación registrada correctamente"
            )
    })
    @PostMapping
    public Notification guardar(
            @RequestBody Notification notification) {

        return service.guardar(notification);
    }

    @Operation(
            summary = "Listar notificaciones",
            description = "Obtiene todas las notificaciones registradas"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Notificaciones obtenidas correctamente"
            )
    })
    @GetMapping
    public List<Notification> listar() {

        return service.listar();
    }

    @GetMapping("/{id}")
    public Notification obtenerPorId(
            @PathVariable Long id) {

        return service.obtenerPorId(id);
    }

    @PutMapping("/{id}")
    public Notification actualizar(
            @PathVariable Long id,
            @RequestBody Notification notification) {

        return service.actualizar(
                id,
                notification
        );
    }

    @DeleteMapping("/{id}")
    public void eliminar(
            @PathVariable Long id) {

        service.eliminar(id);
    }
}