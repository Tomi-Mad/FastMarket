package com.fastmarket.notification_service.controller;

import com.fastmarket.notification_service.entity.Notification;
import com.fastmarket.notification_service.service.NotificationService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    private final NotificationService service;

    public NotificationController(NotificationService service) {
        this.service = service;
    }

    @PostMapping
    public Notification guardar(@RequestBody Notification notification) {
        return service.guardar(notification);
    }

    @GetMapping
    public List<Notification> listar() {
        return service.listar();
    }
}