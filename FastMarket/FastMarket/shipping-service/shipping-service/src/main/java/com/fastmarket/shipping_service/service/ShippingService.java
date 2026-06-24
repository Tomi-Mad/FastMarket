package com.fastmarket.shipping_service.service;

import com.fastmarket.shipping_service.entity.Shipping;
import com.fastmarket.shipping_service.repository.ShippingRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class ShippingService {

    private static final Logger logger =
            LoggerFactory.getLogger(
                    ShippingService.class
            );

    private final ShippingRepository repository;

    public ShippingService(ShippingRepository repository) {
        this.repository = repository;
    }

    public Shipping guardar(Shipping shipping) {

        logger.info(
                "Registrando envío para pedido {}",
                shipping.getOrderId()
        );

        return repository.save(shipping);
    }

    public List<Shipping> listar() {

        logger.info(
                "Listando envíos"
        );

        return repository.findAll();
    }

    public Shipping obtenerPorId(Long id) {

        logger.info(
                "Buscando envío {}",
                id
        );

        return repository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException(
                                "Envío no encontrado"
                        )
                );
    }

    public Shipping actualizar(
            Long id,
            Shipping shippingActualizado) {

        Shipping shipping = repository.findById(id)
                .orElse(null);

        if (shipping != null) {

            shipping.setOrderId(
                    shippingActualizado.getOrderId()
            );

            shipping.setDireccionEntrega(
                    shippingActualizado.getDireccionEntrega()
            );

            shipping.setEmpresaTransporte(
                    shippingActualizado.getEmpresaTransporte()
            );

            shipping.setEstadoEnvio(
                    shippingActualizado.getEstadoEnvio()
            );

            return repository.save(shipping);
        }

        return null;
    }

    public void eliminar(Long id) {

        logger.info(
                "Eliminando envío {}",
                id
        );

        repository.deleteById(id);
    }

    public List<Shipping> buscarPorEstado(
            String estadoEnvio) {

        return repository.findByEstadoEnvio(
                estadoEnvio
        );
    }
}