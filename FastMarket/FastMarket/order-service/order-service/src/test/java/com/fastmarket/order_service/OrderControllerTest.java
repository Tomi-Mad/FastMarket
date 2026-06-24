package com.fastmarket.order_service;

import com.fastmarket.order_service.entity.Order;
import com.fastmarket.order_service.repository.OrderRepository;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fastmarket.order_service.client.ProductClient;
import com.fastmarket.order_service.dto.ProductResponse;
import org.springframework.boot.test.mock.mockito.MockBean;

import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private OrderRepository repository;

    @MockBean
    private ProductClient productClient;

    @Test
    void deberiaGuardarOrder() throws Exception {

        ProductResponse producto = new ProductResponse();
        producto.setPrecio(1000.0);

        when(productClient.obtenerProducto(anyLong()))
                .thenReturn(producto);

        Order order = new Order();

        order.setProductId(1L);
        order.setCantidad(2);

        mockMvc.perform(
                        post("/orders")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(order))
                )
                .andExpect(status().isOk());
    }

    @Test
    void deberiaListarOrders() throws Exception {

        mockMvc.perform(get("/orders"))
                .andExpect(status().isOk());
    }

}