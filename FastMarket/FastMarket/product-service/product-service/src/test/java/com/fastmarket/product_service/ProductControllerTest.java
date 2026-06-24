package com.fastmarket.product_service;

import com.fastmarket.product_service.entity.Product;
import com.fastmarket.product_service.repository.ProductRepository;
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
public class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private ProductRepository repository;

    @Test
    void deberiaGuardarProducto()
            throws Exception {

        Product product = new Product();

        product.setNombre("Mouse");

        product.setPrecio(15000.0);

        product.setStock(20);

        mockMvc.perform(

                        post("/products")

                                .contentType(
                                        MediaType.APPLICATION_JSON
                                )

                                .content(
                                        objectMapper
                                                .writeValueAsString(
                                                        product
                                                )
                                )
                )

                .andExpect(
                        status().isOk()
                )

                .andExpect(
                        jsonPath("$.nombre")
                                .value("Mouse")
                );
    }

    @Test
    void deberiaListarProductos()
            throws Exception {

        mockMvc.perform(

                        get("/products")

                )

                .andExpect(
                        status().isOk()
                );
    }

}
