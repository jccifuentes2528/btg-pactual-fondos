package com.btg.pactual.domain.port;

import com.btg.pactual.domain.entity.Notification;
import reactor.core.publisher.Mono;

/**
 * Puerto (interfaz) que define las operaciones de notificación.
 * Implementación en capa de infraestructura.
 */
public interface NotificationService {

    Mono<Notification> sendEmailNotification(String userId, String recipient, String subject, String message);

    Mono<Notification> sendSmsNotification(String userId, String phoneNumber, String message);

    Mono<Notification> saveNotification(Notification notification);

    Mono<Notification> findNotificationById(String id);
}
