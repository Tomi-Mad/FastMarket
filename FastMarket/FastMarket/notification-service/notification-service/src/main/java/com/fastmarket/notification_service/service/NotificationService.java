package com.fastmarket.notification_service.service;

import com.fastmarket.notification_service.entity.Notification;
import com.fastmarket.notification_service.repository.NotificationRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class NotificationService {

    private static final Logger logger =
            LoggerFactory.getLogger(
                    NotificationService.class
            );

    private final NotificationRepository repository;

    public NotificationService(NotificationRepository repository) {
        this.repository = repository;
    }

    public Notification guardar(Notification notification) {

        logger.info(
                "Creando notificación para usuario {}",
                notification.getUserId()
        );

        return repository.save(notification);
    }

    public List<Notification> listar() {

        logger.info(
                "Listando notificaciones"
        );

        return repository.findAll();
    }

    public Notification obtenerPorId(Long id) {

        logger.info(
                "Buscando notificación {}",
                id
        );

        return repository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException(
                                "Notificación no encontrada"
                        )
                );
    }

    public Notification actualizar(
            Long id,
            Notification notificationActualizada) {

        Notification notification = repository.findById(id)
                .orElse(null);

        if (notification != null) {

            notification.setUserId(
                    notificationActualizada.getUserId()
            );

            notification.setMensaje(
                    notificationActualizada.getMensaje()
            );

            notification.setTipo(
                    notificationActualizada.getTipo()
            );

            notification.setEstado(
                    notificationActualizada.getEstado()
            );

            return repository.save(notification);
        }

        return null;
    }

    public void eliminar(Long id) {

        logger.info(
                "Eliminando notificación {}",
                id
        );

        repository.deleteById(id);
    }
}