package com.btg.pactual.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Entidad Notification - Representa una notificación enviada a un usuario.
 */
@Document(collection = "notifications")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Notification {

    public enum NotificationStatus {
        PENDIENTE,
        ENVIADA,
        FALLIDA
    }

    public enum NotificationChannel {
        EMAIL,
        SMS
    }

    @Id
    private String id;

    @Indexed
    private String userId;

    private String transactionId;

    private String fundName;

    private NotificationChannel channel;

    private String recipient;

    private String subject;

    private String message;

    private NotificationStatus status;

    private String errorMessage;

    private LocalDateTime createdAt;

    private LocalDateTime sentAt;

    /**
     * Crea una nueva notificación de email.
     */
    public static Notification createEmailNotification(String userId, String transactionId, String fundName,
                                                       String recipient, String subject, String message) {
        if (userId == null || userId.trim().isEmpty()) {
            throw new IllegalArgumentException("User ID cannot be null or empty");
        }
        if (recipient == null || recipient.trim().isEmpty()) {
            throw new IllegalArgumentException("Recipient cannot be null or empty");
        }

        return Notification.builder()
                .id(UUID.randomUUID().toString())
                .userId(userId)
                .transactionId(transactionId)
                .fundName(fundName)
                .channel(NotificationChannel.EMAIL)
                .recipient(recipient)
                .subject(subject)
                .message(message)
                .status(NotificationStatus.PENDIENTE)
                .createdAt(LocalDateTime.now())
                .build();
    }

    /**
     * Crea una nueva notificación de SMS.
     */
    public static Notification createSmsNotification(String userId, String transactionId, String fundName,
                                                     String phoneNumber, String message) {
        if (userId == null || userId.trim().isEmpty()) {
            throw new IllegalArgumentException("User ID cannot be null or empty");
        }
        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Phone number cannot be null or empty");
        }

        return Notification.builder()
                .id(UUID.randomUUID().toString())
                .userId(userId)
                .transactionId(transactionId)
                .fundName(fundName)
                .channel(NotificationChannel.SMS)
                .recipient(phoneNumber)
                .message(message)
                .status(NotificationStatus.PENDIENTE)
                .createdAt(LocalDateTime.now())
                .build();
    }

    /**
     * Marca la notificación como enviada.
     */
    public void markAsSent() {
        this.status = NotificationStatus.ENVIADA;
        this.sentAt = LocalDateTime.now();
    }

    /**
     * Marca la notificación como fallida.
     */
    public void markAsFailed(String errorMessage) {
        this.status = NotificationStatus.FALLIDA;
        this.errorMessage = errorMessage;
    }
}
