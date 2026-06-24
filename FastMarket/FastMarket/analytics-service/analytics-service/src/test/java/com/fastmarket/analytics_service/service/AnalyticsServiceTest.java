package com.fastmarket.analytics_service.service;

import com.fastmarket.analytics_service.entity.Analytics;
import com.fastmarket.analytics_service.repository.AnalyticsRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AnalyticsServiceTest {

    @Mock
    private AnalyticsRepository repository;

    @InjectMocks
    private AnalyticsService service;

    @Test
    void guardarAnalytics() {

        Analytics analytics = new Analytics();

        analytics.setTipoReporte("Ventas");
        analytics.setTotalVentas(50);
        analytics.setIngresosTotales(1200000.0);
        analytics.setFechaGeneracion("2026-06-21");

        when(repository.save(analytics))
                .thenReturn(analytics);

        Analytics resultado =
                service.guardar(analytics);

        assertEquals(
                "Ventas",
                resultado.getTipoReporte()
        );

        assertEquals(
                50,
                resultado.getTotalVentas()
        );

        assertEquals(
                1200000.0,
                resultado.getIngresosTotales()
        );
    }

    @Test
    void obtenerAnalyticsPorId() {

        Analytics analytics = new Analytics();

        analytics.setTipoReporte("Ventas");
        analytics.setTotalVentas(50);
        analytics.setIngresosTotales(1200000.0);
        analytics.setFechaGeneracion("2026-06-21");

        when(repository.findById(1L))
                .thenReturn(Optional.of(analytics));

        Analytics resultado =
                service.obtenerPorId(1L);

        assertEquals(
                "Ventas",
                resultado.getTipoReporte()
        );
    }

    @Test
    void actualizarAnalytics() {

        Analytics existente = new Analytics();

        existente.setTipoReporte("A");
        existente.setTotalVentas(10);
        existente.setIngresosTotales(500000.0);
        existente.setFechaGeneracion("2026-01-01");

        Analytics actualizado = new Analytics();

        actualizado.setTipoReporte("B");
        actualizado.setTotalVentas(20);
        actualizado.setIngresosTotales(800000.0);
        actualizado.setFechaGeneracion("2026-06-21");

        when(repository.findById(1L))
                .thenReturn(Optional.of(existente));

        when(repository.save(existente))
                .thenReturn(existente);

        Analytics resultado =
                service.actualizar(
                        1L,
                        actualizado
                );

        assertEquals(
                "B",
                resultado.getTipoReporte()
        );

        assertEquals(
                20,
                resultado.getTotalVentas()
        );

        assertEquals(
                800000.0,
                resultado.getIngresosTotales()
        );
    }
}
