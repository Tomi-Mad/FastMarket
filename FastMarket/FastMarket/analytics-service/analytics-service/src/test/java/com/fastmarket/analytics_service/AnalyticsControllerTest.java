package com.fastmarket.analytics_service;

import com.fastmarket.analytics_service.entity.Analytics;
import com.fastmarket.analytics_service.repository.AnalyticsRepository;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class AnalyticsControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private AnalyticsRepository repository;

    @Test
    void deberiaGuardarAnalytics() throws Exception {

        Analytics analytics = new Analytics();

        analytics.setTipoReporte("VENTAS");
        analytics.setTotalVentas(50);
        analytics.setIngresosTotales(250000.0);
        analytics.setFechaGeneracion("2026-06-23");

        mockMvc.perform(
                        post("/analytics")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(analytics))
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.tipoReporte")
                        .value("VENTAS"));
    }

    @Test
    void deberiaListarAnalytics() throws Exception {

        mockMvc.perform(get("/analytics"))
                .andExpect(status().isOk());
    }

}