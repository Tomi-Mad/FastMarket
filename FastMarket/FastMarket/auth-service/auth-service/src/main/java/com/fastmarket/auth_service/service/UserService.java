package com.fastmarket.auth_service.service;

import com.fastmarket.auth_service.entity.User;
import com.fastmarket.auth_service.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class UserService {

    private static final Logger logger =
            LoggerFactory.getLogger(
                    UserService.class
            );

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User obtenerPorId(Long id) {

        return userRepository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException(
                                "Usuario no encontrado"
                        )
                );
    }

    public User guardar(User user) {

        logger.info(
                "Registrando usuario"
        );

        return userRepository.save(user);
    }

    public List<User> listar() {

        logger.info(
                "Listando usuarios"
        );

        return userRepository.findAll();
    }
}