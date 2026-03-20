package com.btg.pactual.application.service;

import com.btg.pactual.domain.entity.Fund;
import com.btg.pactual.domain.entity.Notification;
import com.btg.pactual.domain.entity.Transaction;
import com.btg.pactual.domain.entity.User;
import com.btg.pactual.domain.port.NotificationService;
import com.btg.pactual.domain.valueobject.NotificationPreference;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

/**
 * Servicio de notificaciones - Gestiona el envío de notificaciones por email y SMS.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationApplicationService {

    private final NotificationService notificationPort;

    /**
     * Envía notificaciones según la preferencia del usuario.
     */
    public Mono<Void> sendNotification(User user, Fund fund, Transaction transaction, String channel) {
        NotificationPreference preference = user.getNotificationPreference();

        if (channel == null || channel.isEmpty()) {
            channel = preference.getType().toString();
        }

        if (channel.equals("NONE")) {
            return Mono.empty();
        }

        String subject = "Transacción en Fondo: " + fund.getName();
        String message = String.format(
                "Se ha realizado una transacción en el fondo %s. Monto: COP %,.2f. Tipo: %s",
                fund.getName(),
                transaction.getAmount().getAmount(),
                transaction.getType().getName()
        );

        if (channel.equals("EMAIL") || channel.equals("BOTH")) {
            if (preference.isEmailEnabled() && user.getEmail() != null) {
                notificationPort.sendEmailNotification(
                        user.getId(),
                        user.getEmail(),
                        subject,
                        message
                ).subscribe(
                        notification -> log.info("Email enviado: {}", notification.getId()),
                        error -> log.error("Error enviando email", error)
                );
            }
        }

        if (channel.equals("SMS") || channel.equals("BOTH")) {
            if (preference.isSmsEnabled() && user.getPhoneNumber() != null) {
                notificationPort.sendSmsNotification(
                        user.getId(),
                        user.getPhoneNumber(),
                        message
                ).subscribe(
                        notification -> log.info("SMS enviado: {}", notification.getId()),
                        error -> log.error("Error enviando SMS", error)
                );
            }
        }

        return Mono.empty();
    }
}
