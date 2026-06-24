package com.fastmarket.cart_service.service;

import com.fastmarket.cart_service.entity.Cart;
import com.fastmarket.cart_service.repository.CartRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CartServiceTest {

    @Mock
    private CartRepository repository;

    @InjectMocks
    private CartService service;

    @Test
    void guardarCart() {

        Cart cart = new Cart();
        cart.setUserId(1L);
        cart.setProductId(2L);
        cart.setCantidad(3);

        when(repository.save(cart))
                .thenReturn(cart);

        Cart resultado =
                service.guardar(cart);

        assertEquals(1L,
                resultado.getUserId());

        assertEquals(2L,
                resultado.getProductId());

        assertEquals(3,
                resultado.getCantidad());
    }

    @Test
    void obtenerCartPorId() {

        Cart cart = new Cart();
        cart.setUserId(1L);
        cart.setProductId(2L);
        cart.setCantidad(3);

        when(repository.findById(1L))
                .thenReturn(Optional.of(cart));

        Cart resultado =
                service.obtenerPorId(1L);

        assertEquals(1L,
                resultado.getUserId());

        assertEquals(2L,
                resultado.getProductId());

        assertEquals(3,
                resultado.getCantidad());
    }

    @Test
    void actualizarCart() {

        Cart existente = new Cart();
        existente.setUserId(1L);
        existente.setProductId(2L);
        existente.setCantidad(3);

        Cart actualizado = new Cart();
        actualizado.setUserId(5L);
        actualizado.setProductId(8L);
        actualizado.setCantidad(10);

        when(repository.findById(1L))
                .thenReturn(Optional.of(existente));

        when(repository.save(existente))
                .thenReturn(existente);

        Cart resultado =
                service.actualizar(
                        1L,
                        actualizado);

        assertEquals(5L,
                resultado.getUserId());

        assertEquals(8L,
                resultado.getProductId());

        assertEquals(10,
                resultado.getCantidad());
    }
}