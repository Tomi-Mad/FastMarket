package com.fastmarket.shipping_service;

import com.fastmarket.shipping_service.entity.Shipping;
import com.fastmarket.shipping_service.repository.ShippingRepository;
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
public class ShippingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private ShippingRepository repository;

    @Test
    void deberiaGuardarShipping() throws Exception {

        Shipping shipping = new Shipping();

        shipping.setOrderId(1L);
        shipping.setDireccionEntrega("Av. Principal 123");
        shipping.setEmpresaTransporte("Chilexpress");
        shipping.setEstadoEnvio("EN CAMINO");

        mockMvc.perform(
                        post("/shipping")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(shipping))
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.estadoEnvio")
                        .value("EN CAMINO"));
    }

    @Test
    void deberiaListarShipping() throws Exception {

        mockMvc.perform(get("/shipping"))
                .andExpect(status().isOk());
    }

}