package com.fastmarket.auth_service;

import org.springframework.security.test.context.support.WithMockUser;
import com.fastmarket.auth_service.entity.User;
import com.fastmarket.auth_service.repository.UserRepository;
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
public class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private UserRepository repository;

    @Test
    @WithMockUser
    void deberiaGuardarUsuario() throws Exception {

        User user = new User();

        user.setNombre("admin");
        user.setPassword("1234");

        mockMvc.perform(
                        post("/auth/users")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(user))
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre")
                        .value("admin"));
    }

    @Test
    @WithMockUser
    void deberiaListarUsuarios() throws Exception {

        mockMvc.perform(get("/auth/users"))
                .andExpect(status().isOk());
    }

}
