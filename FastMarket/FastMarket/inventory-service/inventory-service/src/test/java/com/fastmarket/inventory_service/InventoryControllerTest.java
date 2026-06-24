package com.fastmarket.inventory_service;

import com.fastmarket.inventory_service.entity.Inventory;
import com.fastmarket.inventory_service.repository.InventoryRepository;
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
public class InventoryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private InventoryRepository repository;

    @Test
    void deberiaGuardarInventory() throws Exception {

        Inventory inventory = new Inventory();

        inventory.setProductId(1L);
        inventory.setStockDisponible(100);
        inventory.setUbicacion("Bodega A");

        mockMvc.perform(
                        post("/inventory")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(inventory))
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.ubicacion")
                        .value("Bodega A"));
    }

    @Test
    void deberiaListarInventory() throws Exception {

        mockMvc.perform(get("/inventory"))
                .andExpect(status().isOk());
    }

}
