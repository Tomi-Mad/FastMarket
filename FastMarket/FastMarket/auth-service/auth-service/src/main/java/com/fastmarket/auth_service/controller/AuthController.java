package com.fastmarket.auth_service.controller;

import com.fastmarket.auth_service.dto.LoginRequest;
import com.fastmarket.auth_service.security.JwtUtil;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(
        name = "Auth Controller",
        description = "Operaciones de autenticación"
)

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtUtil jwtUtil;

    public AuthController(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Operation(
            summary = "Iniciar sesión",
            description = "Genera un token JWT para usuarios válidos"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Token generado correctamente"
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Credenciales inválidas"
            )
    })
    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {

        if (request.getUsername().equals("admin")
                && request.getPassword().equals("1234")) {

            return jwtUtil.generarToken(
                    request.getUsername()
            );
        }

        return "Credenciales inválidas";
    }
}