package com.fastmarket.analytics_service.service;

import com.fastmarket.analytics_service.entity.Analytics;
import com.fastmarket.analytics_service.repository.AnalyticsRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class AnalyticsService {

    private static final Logger logger =
            LoggerFactory.getLogger(
                    AnalyticsService.class
            );

    private final AnalyticsRepository repository;

    public AnalyticsService(AnalyticsRepository repository) {
        this.repository = repository;
    }

    public Analytics guardar(
            Analytics analytics) {

        logger.info(
                "Generando reporte {}",
                analytics.getTipoReporte()
        );

        return repository.save(analytics);
    }

    public List<Analytics> listar() {

        logger.info(
                "Listando reportes"
        );

        return repository.findAll();
    }

    public Analytics obtenerPorId(Long id) {

        logger.info(
                "Buscando reporte {}",
                id
        );

        return repository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException(
                                "Reporte no encontrado"
                        )
                );
    }

    public Analytics actualizar(
            Long id,
            Analytics analyticsActualizado) {

        Analytics analytics = repository.findById(id)
                .orElse(null);

        if (analytics != null) {

            analytics.setTipoReporte(
                    analyticsActualizado.getTipoReporte()
            );

            analytics.setTotalVentas(
                    analyticsActualizado.getTotalVentas()
            );

            analytics.setIngresosTotales(
                    analyticsActualizado.getIngresosTotales()
            );

            analytics.setFechaGeneracion(
                    analyticsActualizado.getFechaGeneracion()
            );

            return repository.save(analytics);
        }

        return null;
    }

    public void eliminar(Long id) {

        logger.info(
                "Eliminando reporte {}",
                id
        );

        repository.deleteById(id);
    }
}