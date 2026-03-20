package com.btg.pactual.domain.entity;

import com.btg.pactual.domain.valueobject.Money;
import com.btg.pactual.domain.valueobject.NotificationPreference;
import com.btg.pactual.domain.valueobject.UserRole;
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
 * Entidad User - Agregado raíz que representa un usuario del sistema.
 */
@Document(collection = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    private String id;

    @Indexed(unique = true)
    private String email;

    private String password;

    private String fullName;

    private String phoneNumber;

    private UserRole role;

    private Money balance;

    private NotificationPreference notificationPreference;

    private boolean active;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private LocalDateTime lastLogin;

    /**
     * Crea un nuevo usuario con valores iniciales.
     */
    public static User create(String email, String password, String fullName, UserRole role, Money initialBalance) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be null or empty");
        }
        if (password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("Password cannot be null or empty");
        }
        if (role == null) {
            throw new IllegalArgumentException("Role cannot be null");
        }

        return User.builder()
                .id(UUID.randomUUID().toString())
                .email(email)
                .password(password)
                .fullName(fullName)
                .role(role)
                .balance(initialBalance)
                .notificationPreference(NotificationPreference.none())
                .active(true)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
    }

    /**
     * Valida si el usuario tiene saldo suficiente para una transacción.
     */
    public boolean hasSufficientBalance(Money amount) {
        if (amount == null) {
            throw new IllegalArgumentException("Amount cannot be null");
        }
        return balance.isGreaterThanOrEqual(amount);
    }

    /**
     * Deduce un monto del saldo del usuario.
     */
    public void deductBalance(Money amount) {
        if (amount == null) {
            throw new IllegalArgumentException("Amount cannot be null");
        }
        if (!hasSufficientBalance(amount)) {
            throw new IllegalStateException("Insufficient balance for transaction");
        }
        this.balance = balance.subtract(amount);
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Añade un monto al saldo del usuario.
     */
    public void addBalance(Money amount) {
        if (amount == null) {
            throw new IllegalArgumentException("Amount cannot be null");
        }
        this.balance = balance.add(amount);
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Actualiza la preferencia de notificación del usuario.
     */
    public void updateNotificationPreference(NotificationPreference preference) {
        if (preference == null) {
            throw new IllegalArgumentException("Notification preference cannot be null");
        }
        this.notificationPreference = preference;
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Registra el último login del usuario.
     */
    public void recordLogin() {
        this.lastLogin = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Desactiva el usuario.
     */
    public void deactivate() {
        this.active = false;
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Activa el usuario.
     */
    public void activate() {
        this.active = true;
        this.updatedAt = LocalDateTime.now();
    }
}
