package com.fastmarket.notification_service.service;

import com.fastmarket.notification_service.entity.Notification;
import com.fastmarket.notification_service.repository.NotificationRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class NotificationService {

    private final NotificationRepository repository;

    public NotificationService(NotificationRepository repository) {
        this.repository = repository;
    }

    public Notification guardar(Notification notification) {
        return repository.save(notification);
    }

    public List<Notification> listar() {
        return repository.findAll();
    }
}