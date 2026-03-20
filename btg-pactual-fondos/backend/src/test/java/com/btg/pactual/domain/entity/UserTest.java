package com.btg.pactual.domain.entity;

import com.btg.pactual.domain.valueobject.Money;
import com.btg.pactual.domain.valueobject.NotificationPreference;
import com.btg.pactual.domain.valueobject.UserRole;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para User entity.
 */
@DisplayName("User Entity Tests")
class UserTest {

    private User user;

    @BeforeEach
    void setUp() {
        user = User.create(
                "test@example.com",
                "password123",
                "Test User",
                UserRole.CLIENTE,
                Money.of(500000)
        );
    }

    @Test
    @DisplayName("Should create User with valid data")
    void testCreateUser() {
        assertNotNull(user);
        assertEquals("test@example.com", user.getEmail());
        assertEquals("Test User", user.getFullName());
        assertEquals(UserRole.CLIENTE, user.getRole());
        assertTrue(user.isActive());
    }

    @Test
    @DisplayName("Should throw exception when email is null")
    void testCreateUserWithNullEmail() {
        assertThrows(IllegalArgumentException.class, () ->
                User.create(null, "password", "Name", UserRole.CLIENTE, Money.of(500000))
        );
    }

    @Test
    @DisplayName("Should check sufficient balance")
    void testHasSufficientBalance() {
        assertTrue(user.hasSufficientBalance(Money.of(100000)));
        assertTrue(user.hasSufficientBalance(Money.of(500000)));
        assertFalse(user.hasSufficientBalance(Money.of(600000)));
    }

    @Test
    @DisplayName("Should deduct balance")
    void testDeductBalance() {
        user.deductBalance(Money.of(100000));
        assertEquals(Money.of(400000), user.getBalance());
    }

    @Test
    @DisplayName("Should throw exception when deducting more than available balance")
    void testDeductBalanceExceedsAvailable() {
        assertThrows(IllegalStateException.class, () ->
                user.deductBalance(Money.of(600000))
        );
    }

    @Test
    @DisplayName("Should add balance")
    void testAddBalance() {
        user.deductBalance(Money.of(100000));
        user.addBalance(Money.of(50000));
        assertEquals(Money.of(450000), user.getBalance());
    }

    @Test
    @DisplayName("Should update notification preference")
    void testUpdateNotificationPreference() {
        NotificationPreference preference = NotificationPreference.email("test@example.com");
        user.updateNotificationPreference(preference);
        assertEquals(preference, user.getNotificationPreference());
    }

    @Test
    @DisplayName("Should deactivate user")
    void testDeactivateUser() {
        user.deactivate();
        assertFalse(user.isActive());
    }

    @Test
    @DisplayName("Should activate user")
    void testActivateUser() {
        user.deactivate();
        user.activate();
        assertTrue(user.isActive());
    }
}
