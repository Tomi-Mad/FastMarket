package com.fastmarket.analytics_service.controller;

import com.fastmarket.analytics_service.entity.Analytics;
import com.fastmarket.analytics_service.service.AnalyticsService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/analytics")
public class AnalyticsController {

    private final AnalyticsService service;

    public AnalyticsController(AnalyticsService service) {
        this.service = service;
    }

    @PostMapping
    public Analytics guardar(@RequestBody Analytics analytics) {
        return service.guardar(analytics);
    }

    @GetMapping
    public List<Analytics> listar() {
        return service.listar();
    }
}