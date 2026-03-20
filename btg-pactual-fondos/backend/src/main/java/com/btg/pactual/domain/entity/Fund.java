package com.btg.pactual.domain.entity;

import com.btg.pactual.domain.valueobject.Money;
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
 * Entidad Fund - Representa un fondo de inversión disponible en el sistema.
 */
@Document(collection = "funds")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Fund {

    @Id
    private String id;

    @Indexed(unique = true)
    private String name;

    private Money minAmount;

    private String category;

    private String description;

    private boolean active;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    /**
     * Crea un nuevo fondo.
     */
    public static Fund create(String name, Money minAmount, String category, String description) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Fund name cannot be null or empty");
        }
        if (minAmount == null) {
            throw new IllegalArgumentException("Minimum amount cannot be null");
        }
        if (category == null || category.trim().isEmpty()) {
            throw new IllegalArgumentException("Category cannot be null or empty");
        }

        return Fund.builder()
                .id(UUID.randomUUID().toString())
                .name(name)
                .minAmount(minAmount)
                .category(category)
                .description(description)
                .active(true)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
    }

    /**
     * Valida si un monto cumple con el mínimo requerido.
     */
    public boolean meetsMinimumAmount(Money amount) {
        if (amount == null) {
            throw new IllegalArgumentException("Amount cannot be null");
        }
        return amount.isGreaterThanOrEqual(minAmount);
    }

    /**
     * Desactiva el fondo.
     */
    public void deactivate() {
        this.active = false;
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Activa el fondo.
     */
    public void activate() {
        this.active = true;
        this.updatedAt = LocalDateTime.now();
    }
}
