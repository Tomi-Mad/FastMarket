package com.fastmarket.payment_service;

import com.fastmarket.payment_service.entity.Payment;
import com.fastmarket.payment_service.repository.PaymentRepository;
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
public class PaymentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private PaymentRepository repository;

    @Test
    void deberiaGuardarPayment() throws Exception {

        Payment payment = new Payment();

        payment.setOrderId(1L);
        payment.setMonto(50000.0);
        payment.setEstado("PAGADO");

        mockMvc.perform(
                        post("/payments")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(payment))
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.estado")
                        .value("PAGADO"));
    }

    @Test
    void deberiaListarPayments() throws Exception {

        mockMvc.perform(get("/payments"))
                .andExpect(status().isOk());
    }

}