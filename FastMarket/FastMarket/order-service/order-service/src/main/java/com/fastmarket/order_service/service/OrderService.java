package com.fastmarket.order_service.service;

import com.fastmarket.order_service.client.ProductClient;
import com.fastmarket.order_service.dto.ProductResponse;
import com.fastmarket.order_service.entity.Order;
import com.fastmarket.order_service.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@Service
public class OrderService {

    private static final Logger logger =
            LoggerFactory.getLogger(
                    OrderService.class
            );

    private final OrderRepository repository;
    private final ProductClient productClient;

    public OrderService(OrderRepository repository,
                        ProductClient productClient) {

        this.repository = repository;
        this.productClient = productClient;
    }

    public Order guardar(Order order) {

        logger.info(
                "Creando pedido del producto {}",
                order.getProductId()
        );

        ProductResponse producto =
                productClient.obtenerProducto(order.getProductId());

        if (producto != null) {

            Double total =
                    producto.getPrecio() * order.getCantidad();

            order.setTotal(total);

            logger.info(
                    "Total calculado: {}",
                    total
            );
        }

        return repository.save(order);
    }

    public List<Order> listar() {

        logger.info(
                "Listando pedidos"
        );

        return repository.findAll();
    }

    public Order obtenerPorId(Long id) {

        logger.info(
                "Buscando pedido {}",
                id
        );

        return repository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException(
                                "Pedido no encontrado"
                        )
                );
    }

    public Order actualizar(
            Long id,
            Order orderActualizada) {

        Order order = repository.findById(id)
                .orElse(null);

        if (order != null) {

            order.setProductId(
                    orderActualizada.getProductId()
            );

            order.setCantidad(
                    orderActualizada.getCantidad()
            );

            order.setTotal(
                    orderActualizada.getTotal()
            );

            return repository.save(order);
        }

        return null;
    }

    public void eliminar(Long id) {

        logger.info(
                "Eliminando pedido {}",
                id
        );

        repository.deleteById(id);
    }
}