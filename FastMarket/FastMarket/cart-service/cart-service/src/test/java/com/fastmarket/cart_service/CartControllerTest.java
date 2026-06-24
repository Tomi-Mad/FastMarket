package com.fastmarket.cart_service;

import com.fastmarket.cart_service.entity.Cart;
import com.fastmarket.cart_service.repository.CartRepository;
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
public class CartControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private CartRepository repository;

    @Test
    void deberiaGuardarCart() throws Exception {

        Cart cart = new Cart();

        cart.setUserId(1L);
        cart.setProductId(1L);
        cart.setCantidad(2);

        mockMvc.perform(
                        post("/cart")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(cart))
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.cantidad")
                        .value(2));
    }

    @Test
    void deberiaListarCart() throws Exception {

        mockMvc.perform(get("/cart"))
                .andExpect(status().isOk());
    }

}