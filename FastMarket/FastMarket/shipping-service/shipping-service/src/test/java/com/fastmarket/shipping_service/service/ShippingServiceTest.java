package com.fastmarket.shipping_service.service;

import com.fastmarket.shipping_service.entity.Shipping;
import com.fastmarket.shipping_service.repository.ShippingRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ShippingServiceTest {

    @Mock
    private ShippingRepository repository;

    @InjectMocks
    private ShippingService service;

    @Test
    void guardarShipping() {

        Shipping shipping = new Shipping();
        shipping.setOrderId(1L);
        shipping.setDireccionEntrega("Av. Principal 123");
        shipping.setEmpresaTransporte("Chilexpress");
        shipping.setEstadoEnvio("EN CAMINO");

        when(repository.save(shipping))
                .thenReturn(shipping);

        Shipping resultado = service.guardar(shipping);

        assertEquals(1L, resultado.getOrderId());
        assertEquals("Av. Principal 123", resultado.getDireccionEntrega());
        assertEquals("Chilexpress", resultado.getEmpresaTransporte());
        assertEquals("EN CAMINO", resultado.getEstadoEnvio());
    }

    @Test
    void obtenerShippingPorId() {

        Shipping shipping = new Shipping();
        shipping.setOrderId(1L);
        shipping.setDireccionEntrega("Av. Principal 123");
        shipping.setEmpresaTransporte("Chilexpress");
        shipping.setEstadoEnvio("EN CAMINO");

        when(repository.findById(1L))
                .thenReturn(Optional.of(shipping));

        Shipping resultado =
                service.obtenerPorId(1L);

        assertEquals(1L, resultado.getOrderId());
        assertEquals("Av. Principal 123", resultado.getDireccionEntrega());
        assertEquals("Chilexpress", resultado.getEmpresaTransporte());
        assertEquals("EN CAMINO", resultado.getEstadoEnvio());
    }

    @Test
    void actualizarShipping() {

        Shipping existente = new Shipping();
        existente.setOrderId(1L);
        existente.setDireccionEntrega("A");
        existente.setEmpresaTransporte("Empresa A");
        existente.setEstadoEnvio("PENDIENTE");

        Shipping actualizado = new Shipping();
        actualizado.setOrderId(2L);
        actualizado.setDireccionEntrega("B");
        actualizado.setEmpresaTransporte("Empresa B");
        actualizado.setEstadoEnvio("ENTREGADO");

        when(repository.findById(1L))
                .thenReturn(Optional.of(existente));

        when(repository.save(existente))
                .thenReturn(existente);

        Shipping resultado =
                service.actualizar(1L, actualizado);

        assertEquals(2L, resultado.getOrderId());
        assertEquals("B", resultado.getDireccionEntrega());
        assertEquals("Empresa B", resultado.getEmpresaTransporte());
        assertEquals("ENTREGADO", resultado.getEstadoEnvio());
    }
}