package com.fastmarket.auth_service.service;

import com.fastmarket.auth_service.entity.User;
import com.fastmarket.auth_service.repository.UserRepository;
import com.fastmarket.auth_service.service.UserService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository repository;

    @InjectMocks
    private UserService service;

    @Test
    void deberiaGuardarUsuario() {

        User user = new User();

        user.setNombre("admin");
        user.setPassword("1234");

        when(repository.save(user))
                .thenReturn(user);

        User resultado =
                service.guardar(user);

        assertNotNull(resultado);

        assertEquals(
                "admin",
                resultado.getNombre()
        );

        verify(repository)
                .save(user);
    }

    @Test
    void deberiaListarUsuarios() {

        service.listar();

        verify(repository)
                .findAll();
    }

}