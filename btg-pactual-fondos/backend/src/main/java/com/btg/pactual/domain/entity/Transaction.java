package com.btg.pactual.domain.entity;

import com.btg.pactual.domain.valueobject.Money;
import com.btg.pactual.domain.valueobject.TransactionType;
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
 * Entidad Transaction - Representa una transacción de suscripción o cancelación de fondo.
 */
@Document(collection = "transactions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transaction {

    @Id
    private String id;

    @Indexed
    private String userId;

    @Indexed
    private String fundId;

    private String fundName;

    private TransactionType type;

    private Money amount;

    private String status;

    private String description;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    /**
     * Crea una nueva transacción de suscripción.
     */
    public static Transaction createSubscription(String userId, String fundId, String fundName, Money amount) {
        if (userId == null || userId.trim().isEmpty()) {
            throw new IllegalArgumentException("User ID cannot be null or empty");
        }
        if (fundId == null || fundId.trim().isEmpty()) {
            throw new IllegalArgumentException("Fund ID cannot be null or empty");
        }
        if (amount == null) {
            throw new IllegalArgumentException("Amount cannot be null");
        }

        return Transaction.builder()
                .id(UUID.randomUUID().toString())
                .userId(userId)
                .fundId(fundId)
                .fundName(fundName)
                .type(TransactionType.SUSCRIPCION)
                .amount(amount)
                .status("COMPLETADA")
                .description("Suscripción al fondo " + fundName)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
    }

    /**
     * Crea una nueva transacción de cancelación.
     */
    public static Transaction createCancellation(String userId, String fundId, String fundName, Money amount) {
        if (userId == null || userId.trim().isEmpty()) {
            throw new IllegalArgumentException("User ID cannot be null or empty");
        }
        if (fundId == null || fundId.trim().isEmpty()) {
            throw new IllegalArgumentException("Fund ID cannot be null or empty");
        }
        if (amount == null) {
            throw new IllegalArgumentException("Amount cannot be null");
        }

        return Transaction.builder()
                .id(UUID.randomUUID().toString())
                .userId(userId)
                .fundId(fundId)
                .fundName(fundName)
                .type(TransactionType.CANCELACION)
                .amount(amount)
                .status("COMPLETADA")
                .description("Cancelación de suscripción al fondo " + fundName)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
    }

    /**
     * Marca la transacción como completada.
     */
    public void markAsCompleted() {
        this.status = "COMPLETADA";
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Marca la transacción como fallida.
     */
    public void markAsFailed(String reason) {
        this.status = "FALLIDA";
        this.description = reason;
        this.updatedAt = LocalDateTime.now();
    }
}
