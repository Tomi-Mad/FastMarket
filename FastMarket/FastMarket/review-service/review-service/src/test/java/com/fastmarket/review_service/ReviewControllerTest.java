package com.fastmarket.review_service;

import com.fastmarket.review_service.entity.Review;
import com.fastmarket.review_service.repository.ReviewRepository;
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
public class ReviewControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private ReviewRepository repository;

    @Test
    void deberiaGuardarReview() throws Exception {

        Review review = new Review();

        review.setUserId(1L);
        review.setProductId(1L);
        review.setPuntuacion(5);
        review.setComentario("Excelente producto");

        mockMvc.perform(
                        post("/reviews")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(review))
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.puntuacion")
                        .value(5));
    }

    @Test
    void deberiaListarReviews() throws Exception {

        mockMvc.perform(get("/reviews"))
                .andExpect(status().isOk());
    }

}
