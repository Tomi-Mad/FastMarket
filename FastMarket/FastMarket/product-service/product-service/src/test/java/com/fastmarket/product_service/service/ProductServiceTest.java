package com.fastmarket.product_service.service;

import com.fastmarket.product_service.entity.Product;
import com.fastmarket.product_service.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductService service;

    @Test
    void guardarProducto() {

        // Given
        Product producto = new Product();
        producto.setNombre("Laptop");
        producto.setPrecio(800000.0);
        producto.setStock(10);

        when(repository.save(producto))
                .thenReturn(producto);

        // When
        Product resultado = service.guardar(producto);

        // Then
        assertEquals("Laptop",
                resultado.getNombre());

        assertEquals(800000.0,
                resultado.getPrecio());

        assertEquals(10,
                resultado.getStock());
    }

    @Test
    void buscarProductoPorId() {

        // Given
        Product producto = new Product();
        producto.setNombre("Laptop");
        producto.setPrecio(800000.0);
        producto.setStock(10);

        when(repository.findById(1L))
                .thenReturn(
                        java.util.Optional.of(producto)
                );

        // When
        Product resultado =
                service.buscarPorId(1L);

        // Then
        assertEquals(
                "Laptop",
                resultado.getNombre()
        );

        assertEquals(
                800000.0,
                resultado.getPrecio()
        );

        assertEquals(
                10,
                resultado.getStock()
        );
    }

    @Test
    void actualizarProducto() {

        // Given
        Product productoExistente = new Product();
        productoExistente.setNombre("Laptop");
        productoExistente.setPrecio(800000.0);
        productoExistente.setStock(10);

        Product productoActualizado = new Product();
        productoActualizado.setNombre("Laptop Gamer");
        productoActualizado.setPrecio(950000.0);
        productoActualizado.setStock(8);

        when(repository.findById(1L))
                .thenReturn(
                        java.util.Optional.of(productoExistente)
                );

        when(repository.save(productoExistente))
                .thenReturn(productoExistente);

        // When
        Product resultado =
                service.actualizar(
                        1L,
                        productoActualizado
                );

        // Then
        assertEquals(
                "Laptop Gamer",
                resultado.getNombre()
        );

        assertEquals(
                950000.0,
                resultado.getPrecio()
        );

        assertEquals(
                8,
                resultado.getStock()
        );
    }
}