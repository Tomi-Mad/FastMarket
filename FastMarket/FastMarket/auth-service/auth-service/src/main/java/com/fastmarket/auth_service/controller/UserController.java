package com.fastmarket.auth_service.controller;

import com.fastmarket.auth_service.entity.User;
import com.fastmarket.auth_service.service.UserService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/auth/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public User guardar(@RequestBody User user) {
        return userService.guardar(user);
    }

    @GetMapping
    public List<User> listar() {
        return userService.listar();
    }
}