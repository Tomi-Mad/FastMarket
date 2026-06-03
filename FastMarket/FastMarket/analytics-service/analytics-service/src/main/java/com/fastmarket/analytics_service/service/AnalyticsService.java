package com.fastmarket.analytics_service.service;

import com.fastmarket.analytics_service.entity.Analytics;
import com.fastmarket.analytics_service.repository.AnalyticsRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AnalyticsService {

    private final AnalyticsRepository repository;

    public AnalyticsService(AnalyticsRepository repository) {
        this.repository = repository;
    }

    public Analytics guardar(Analytics analytics) {
        return repository.save(analytics);
    }

    public List<Analytics> listar() {
        return repository.findAll();
    }
}