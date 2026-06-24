package com.fastmarket.payment_service.service;

import com.fastmarket.payment_service.entity.Payment;
import com.fastmarket.payment_service.repository.PaymentRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class PaymentService {

    private static final Logger logger =
            LoggerFactory.getLogger(
                    PaymentService.class
            );

    private final PaymentRepository repository;

    public PaymentService(PaymentRepository repository) {
        this.repository = repository;
    }

    public Payment guardar(Payment payment) {

        logger.info(
                "Registrando pago para pedido {}",
                payment.getOrderId()
        );

        return repository.save(payment);
    }

    public List<Payment> listar() {

        logger.info(
                "Listando pagos"
        );

        return repository.findAll();
    }

    public Payment obtenerPorId(Long id) {

        logger.info(
                "Buscando pago {}",
                id
        );

        return repository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException(
                                "Pago no encontrado"
                        )
                );
    }

    public Payment actualizar(
            Long id,
            Payment paymentActualizado) {

        Payment payment = repository.findById(id)
                .orElse(null);

        if (payment != null) {

            payment.setOrderId(
                    paymentActualizado.getOrderId()
            );

            payment.setMonto(
                    paymentActualizado.getMonto()
            );

            payment.setEstado(
                    paymentActualizado.getEstado()
            );

            return repository.save(payment);
        }

        return null;
    }

    public void eliminar(Long id) {

        logger.info(
                "Eliminando pago {}",
                id
        );

        repository.deleteById(id);
    }

    public List<Payment> buscarPorEstado(
            String estado) {

        return repository.findByEstado(
                estado
        );
    }
}