package com.btg.pactual.infrastructure.notification;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

/**
 * Proveedor de notificaciones por SMS.
 * Implementación simulada para desarrollo.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class SmsNotificationProvider {

    @Value("${app.notification.sms.enabled:false}")
    private boolean smsEnabled;

    /**
     * Envía una notificación por SMS.
     */
    public Mono<Void> send(String phoneNumber, String message) {
        if (!smsEnabled) {
            log.debug("SMS notifications are disabled");
            return Mono.empty();
        }

        return Mono.fromRunnable(() -> {
            log.info("SMS enviado a: {}", phoneNumber);
            log.info("Mensaje: {}", message);
            // En producción, aquí se integraría con un servicio real de SMS
            // como Twilio, AWS SNS, etc.
        });
    }
}
