package com.fastmarket.cart_service.service;

import com.fastmarket.cart_service.entity.Cart;
import com.fastmarket.cart_service.repository.CartRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class CartService {

    private static final Logger logger =
            LoggerFactory.getLogger(
                    CartService.class
            );

    private final CartRepository repository;

    public CartService(CartRepository repository) {
        this.repository = repository;
    }

    public Cart guardar(Cart cart) {

        logger.info(
                "Guardando carrito del usuario {}",
                cart.getUserId()
        );

        return repository.save(cart);
    }

    public List<Cart> listar() {

        logger.info(
                "Listando carritos"

        );
        return repository.findAll();
    }

    public Cart obtenerPorId(Long id) {

        logger.info(
                "Buscando carrito {}",
                id
        );

        return repository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException(
                                "Carrito no encontrado"
                        )
                );
    }

    public Cart actualizar(
            Long id,
            Cart cartActualizado) {

        Cart cart = repository.findById(id)
                .orElse(null);

        if (cart != null) {

            cart.setUserId(
                    cartActualizado.getUserId()
            );

            cart.setProductId(
                    cartActualizado.getProductId()
            );

            cart.setCantidad(
                    cartActualizado.getCantidad()
            );

            return repository.save(cart);
        }

        return null;
    }

    public void eliminar(Long id) {

        logger.info(
                "Eliminando carrito {}",
                id
        );

        repository.deleteById(id);
    }
}