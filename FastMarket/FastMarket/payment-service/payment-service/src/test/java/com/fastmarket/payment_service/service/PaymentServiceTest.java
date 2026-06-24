package com.fastmarket.payment_service.service;

import com.fastmarket.payment_service.entity.Payment;
import com.fastmarket.payment_service.repository.PaymentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class PaymentServiceTest {

    @Mock
    private PaymentRepository repository;

    @InjectMocks
    private PaymentService service;

    @Test
    void guardarPayment() {

        Payment payment = new Payment();
        payment.setOrderId(1L);
        payment.setMonto(50000.0);
        payment.setEstado("PENDIENTE");

        when(repository.save(payment))
                .thenReturn(payment);

        Payment resultado =
                service.guardar(payment);

        assertEquals(1L,
                resultado.getOrderId());

        assertEquals(50000.0,
                resultado.getMonto());

        assertEquals("PENDIENTE",
                resultado.getEstado());
    }

    @Test
    void obtenerPaymentPorId() {

        Payment payment = new Payment();
        payment.setOrderId(1L);
        payment.setMonto(50000.0);
        payment.setEstado("PENDIENTE");

        when(repository.findById(1L))
                .thenReturn(Optional.of(payment));

        Payment resultado =
                service.obtenerPorId(1L);

        assertEquals(1L,
                resultado.getOrderId());

        assertEquals(50000.0,
                resultado.getMonto());

        assertEquals("PENDIENTE",
                resultado.getEstado());
    }

    @Test
    void actualizarPayment() {

        Payment existente = new Payment();
        existente.setOrderId(1L);
        existente.setMonto(50000.0);
        existente.setEstado("PENDIENTE");

        Payment actualizado = new Payment();
        actualizado.setOrderId(2L);
        actualizado.setMonto(100000.0);
        actualizado.setEstado("PAGADO");

        when(repository.findById(1L))
                .thenReturn(Optional.of(existente));

        when(repository.save(existente))
                .thenReturn(existente);

        Payment resultado =
                service.actualizar(
                        1L,
                        actualizado);

        assertEquals(2L,
                resultado.getOrderId());

        assertEquals(100000.0,
                resultado.getMonto());

        assertEquals("PAGADO",
                resultado.getEstado());
    }
}
