package com.btg.pactual.infrastructure.notification;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

/**
 * Proveedor de notificaciones por email.
 * Implementación simulada para desarrollo.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class EmailNotificationProvider {

    @Value("${app.notification.email.enabled:false}")
    private boolean emailEnabled;

    /**
     * Envía una notificación por email.
     */
    public Mono<Void> send(String recipient, String subject, String message) {
        if (!emailEnabled) {
            log.debug("Email notifications are disabled");
            return Mono.empty();
        }

        return Mono.fromRunnable(() -> {
            log.info("Email enviado a: {}", recipient);
            log.info("Asunto: {}", subject);
            log.info("Mensaje: {}", message);
            // En producción, aquí se integraría con un servicio real de email
            // como SendGrid, AWS SES, etc.
        });
    }
}
