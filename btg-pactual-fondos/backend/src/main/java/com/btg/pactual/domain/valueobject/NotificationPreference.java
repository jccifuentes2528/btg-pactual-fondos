package com.btg.pactual.domain.valueobject;

import java.io.Serializable;
import java.util.Objects;

/**
 * Value Object que representa la preferencia de notificación de un usuario.
 */
public class NotificationPreference implements Serializable {

    private static final long serialVersionUID = 1L;

    public enum NotificationType {
        EMAIL("Email"),
        SMS("SMS"),
        BOTH("Email y SMS"),
        NONE("Sin notificaciones");

        private final String description;

        NotificationType(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    private final NotificationType type;
    private final String email;
    private final String phoneNumber;

    private NotificationPreference(NotificationType type, String email, String phoneNumber) {
        if (type == null) {
            throw new IllegalArgumentException("Notification type cannot be null");
        }
        this.type = type;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public static NotificationPreference email(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be null or empty");
        }
        return new NotificationPreference(NotificationType.EMAIL, email, null);
    }

    public static NotificationPreference sms(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Phone number cannot be null or empty");
        }
        return new NotificationPreference(NotificationType.SMS, null, phoneNumber);
    }

    public static NotificationPreference both(String email, String phoneNumber) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be null or empty");
        }
        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Phone number cannot be null or empty");
        }
        return new NotificationPreference(NotificationType.BOTH, email, phoneNumber);
    }

    public static NotificationPreference none() {
        return new NotificationPreference(NotificationType.NONE, null, null);
    }

    public NotificationType getType() {
        return type;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public boolean isEmailEnabled() {
        return type == NotificationType.EMAIL || type == NotificationType.BOTH;
    }

    public boolean isSmsEnabled() {
        return type == NotificationType.SMS || type == NotificationType.BOTH;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        NotificationPreference that = (NotificationPreference) o;
        return type == that.type &&
               Objects.equals(email, that.email) &&
               Objects.equals(phoneNumber, that.phoneNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, email, phoneNumber);
    }

    @Override
    public String toString() {
        return "NotificationPreference{" +
               "type=" + type +
               ", email='" + email + '\'' +
               ", phoneNumber='" + phoneNumber + '\'' +
               '}';
    }
}
