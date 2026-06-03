package com.fastmarket.auth_service.dto;

import lombok.Data;

@Data
public class UserRequest {
    private String nombre;
    private String email;
    private String password;
}