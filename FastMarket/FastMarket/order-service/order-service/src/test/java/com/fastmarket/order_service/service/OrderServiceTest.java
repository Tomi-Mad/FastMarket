package com.fastmarket.order_service.service;

import com.fastmarket.order_service.client.ProductClient;
import com.fastmarket.order_service.dto.ProductResponse;
import com.fastmarket.order_service.entity.Order;
import com.fastmarket.order_service.repository.OrderRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {

    @Mock
    private OrderRepository repository;

    @Mock
    private ProductClient productClient;

    @InjectMocks
    private OrderService service;

    @Test
    void guardarOrder() {

        Order order = new Order();

        order.setProductId(1L);
        order.setCantidad(2);

        ProductResponse producto =
                new ProductResponse();

        producto.setPrecio(800000.0);

        when(productClient.obtenerProducto(1L))
                .thenReturn(producto);

        when(repository.save(order))
                .thenReturn(order);

        Order resultado =
                service.guardar(order);

        assertEquals(
                1600000.0,
                resultado.getTotal()
        );
    }
}