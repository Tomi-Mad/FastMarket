package com.fastmarket.auth_service.controller;

import com.fastmarket.auth_service.dto.LoginRequest;
import com.fastmarket.auth_service.security.JwtUtil;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtUtil jwtUtil;

    public AuthController(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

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