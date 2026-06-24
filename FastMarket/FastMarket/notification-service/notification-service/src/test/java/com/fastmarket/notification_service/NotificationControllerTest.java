package com.fastmarket.notification_service;

import com.fastmarket.notification_service.entity.Notification;
import com.fastmarket.notification_service.repository.NotificationRepository;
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
public class NotificationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private NotificationRepository repository;

    @Test
    void deberiaGuardarNotification() throws Exception {

        Notification notification = new Notification();

        notification.setUserId(1L);
        notification.setMensaje("Pedido enviado");
        notification.setTipo("EMAIL");
        notification.setEstado("ENVIADO");

        mockMvc.perform(
                        post("/notifications")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(notification))
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.estado")
                        .value("ENVIADO"));
    }

    @Test
    void deberiaListarNotifications() throws Exception {

        mockMvc.perform(get("/notifications"))
                .andExpect(status().isOk());
    }

}