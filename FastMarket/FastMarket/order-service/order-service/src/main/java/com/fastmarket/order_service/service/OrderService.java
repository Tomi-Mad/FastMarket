package com.fastmarket.order_service.service;

import com.fastmarket.order_service.client.ProductClient;
import com.fastmarket.order_service.dto.ProductResponse;
import com.fastmarket.order_service.entity.Order;
import com.fastmarket.order_service.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository repository;
    private final ProductClient productClient;

    public OrderService(OrderRepository repository,
                        ProductClient productClient) {

        this.repository = repository;
        this.productClient = productClient;
    }

    public Order guardar(Order order) {

        ProductResponse producto =
                productClient.obtenerProducto(order.getProductId());

        if (producto != null) {

            Double total =
                    producto.getPrecio() * order.getCantidad();

            order.setTotal(total);
        }

        return repository.save(order);
    }

    public List<Order> listar() {
        return repository.findAll();
    }
}