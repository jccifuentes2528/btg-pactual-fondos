package com.btg.pactual.application.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * DTO para Notification - Transferencia de datos de notificación.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotificationDTO {

    private String id;
    private String userId;
    private String transactionId;
    private String fundName;
    private String channel; // EMAIL, SMS
    private String recipient;
    private String subject;
    private String message;
    private String status; // PENDIENTE, ENVIADA, FALLIDA
    private String errorMessage;
    private LocalDateTime createdAt;
    private LocalDateTime sentAt;
}
