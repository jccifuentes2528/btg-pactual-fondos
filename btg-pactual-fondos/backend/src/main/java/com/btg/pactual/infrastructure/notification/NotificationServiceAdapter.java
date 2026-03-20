package com.btg.pactual.infrastructure.notification;

import com.btg.pactual.domain.entity.Notification;
import com.btg.pactual.domain.port.NotificationService;
import com.btg.pactual.infrastructure.persistence.NotificationMongoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

/**
 * Adaptador que implementa el puerto NotificationService.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class NotificationServiceAdapter implements NotificationService {

    private final NotificationMongoRepository notificationRepository;
    private final EmailNotificationProvider emailProvider;
    private final SmsNotificationProvider smsProvider;

    @Override
    public Mono<Notification> sendEmailNotification(String userId, String recipient, String subject, String message) {
        Notification notification = Notification.createEmailNotification(userId, null, null, recipient, subject, message);

        return emailProvider.send(recipient, subject, message)
                .then(Mono.fromCallable(() -> {
                    notification.markAsSent();
                    return notification;
                }))
                .onErrorResume(error -> {
                    notification.markAsFailed(error.getMessage());
                    log.error("Error enviando email a {}: {}", recipient, error.getMessage());
                    return Mono.just(notification);
                })
                .flatMap(notificationRepository::save);
    }

    @Override
    public Mono<Notification> sendSmsNotification(String userId, String phoneNumber, String message) {
        Notification notification = Notification.createSmsNotification(userId, null, null, phoneNumber, message);

        return smsProvider.send(phoneNumber, message)
                .then(Mono.fromCallable(() -> {
                    notification.markAsSent();
                    return notification;
                }))
                .onErrorResume(error -> {
                    notification.markAsFailed(error.getMessage());
                    log.error("Error enviando SMS a {}: {}", phoneNumber, error.getMessage());
                    return Mono.just(notification);
                })
                .flatMap(notificationRepository::save);
    }

    @Override
    public Mono<Notification> saveNotification(Notification notification) {
        return notificationRepository.save(notification);
    }

    @Override
    public Mono<Notification> findNotificationById(String id) {
        return notificationRepository.findById(id);
    }
}
