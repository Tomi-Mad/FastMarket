package com.fastmarket.notification_service.service;

import com.fastmarket.notification_service.entity.Notification;
import com.fastmarket.notification_service.repository.NotificationRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class NotificationServiceTest {

    @Mock
    private NotificationRepository repository;

    @InjectMocks
    private NotificationService service;

    @Test
    void guardarNotification() {

        Notification notification = new Notification();
        notification.setUserId(1L);
        notification.setMensaje("Compra realizada");
        notification.setTipo("EMAIL");
        notification.setEstado("ENVIADO");

        when(repository.save(notification))
                .thenReturn(notification);

        Notification resultado =
                service.guardar(notification);

        assertEquals(1L, resultado.getUserId());
        assertEquals("Compra realizada", resultado.getMensaje());
        assertEquals("EMAIL", resultado.getTipo());
        assertEquals("ENVIADO", resultado.getEstado());
    }

    @Test
    void obtenerNotificationPorId() {

        Notification notification = new Notification();
        notification.setUserId(1L);
        notification.setMensaje("Compra realizada");
        notification.setTipo("EMAIL");
        notification.setEstado("ENVIADO");

        when(repository.findById(1L))
                .thenReturn(Optional.of(notification));

        Notification resultado =
                service.obtenerPorId(1L);

        assertEquals(1L, resultado.getUserId());
        assertEquals("Compra realizada", resultado.getMensaje());
        assertEquals("EMAIL", resultado.getTipo());
        assertEquals("ENVIADO", resultado.getEstado());
    }

    @Test
    void actualizarNotification() {

        Notification existente = new Notification();
        existente.setUserId(1L);
        existente.setMensaje("Mensaje A");
        existente.setTipo("SMS");
        existente.setEstado("PENDIENTE");

        Notification actualizado = new Notification();
        actualizado.setUserId(5L);
        actualizado.setMensaje("Mensaje B");
        actualizado.setTipo("EMAIL");
        actualizado.setEstado("ENVIADO");

        when(repository.findById(1L))
                .thenReturn(Optional.of(existente));

        when(repository.save(existente))
                .thenReturn(existente);

        Notification resultado =
                service.actualizar(1L, actualizado);

        assertEquals(5L, resultado.getUserId());
        assertEquals("Mensaje B", resultado.getMensaje());
        assertEquals("EMAIL", resultado.getTipo());
        assertEquals("ENVIADO", resultado.getEstado());
    }
}