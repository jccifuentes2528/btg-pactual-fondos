package com.btg.pactual.domain.valueobject;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para Money value object.
 */
@DisplayName("Money Value Object Tests")
class MoneyTest {

    @Test
    @DisplayName("Should create Money with valid amount")
    void testCreateMoneyWithValidAmount() {
        Money money = Money.of(100000);
        assertNotNull(money);
        assertEquals(BigDecimal.valueOf(100000).setScale(2, java.math.RoundingMode.HALF_UP), money.getAmount());
    }

    @Test
    @DisplayName("Should throw exception when amount is null")
    void testCreateMoneyWithNullAmount() {
        assertThrows(IllegalArgumentException.class, () -> Money.of((BigDecimal) null));
    }

    @Test
    @DisplayName("Should throw exception when amount is negative")
    void testCreateMoneyWithNegativeAmount() {
        assertThrows(IllegalArgumentException.class, () -> Money.of(-100));
    }

    @Test
    @DisplayName("Should add two Money objects")
    void testAddMoney() {
        Money money1 = Money.of(100000);
        Money money2 = Money.of(50000);
        Money result = money1.add(money2);
        assertEquals(BigDecimal.valueOf(150000).setScale(2, java.math.RoundingMode.HALF_UP), result.getAmount());
    }

    @Test
    @DisplayName("Should subtract two Money objects")
    void testSubtractMoney() {
        Money money1 = Money.of(100000);
        Money money2 = Money.of(30000);
        Money result = money1.subtract(money2);
        assertEquals(BigDecimal.valueOf(70000).setScale(2, java.math.RoundingMode.HALF_UP), result.getAmount());
    }

    @Test
    @DisplayName("Should compare Money objects correctly")
    void testCompareMoney() {
        Money money1 = Money.of(100000);
        Money money2 = Money.of(50000);
        
        assertTrue(money1.isGreaterThan(money2));
        assertTrue(money1.isGreaterThanOrEqual(money2));
        assertFalse(money1.isLessThan(money2));
        assertFalse(money1.isEqual(money2));
    }

    @Test
    @DisplayName("Should identify zero Money")
    void testIsZero() {
        Money zeroMoney = Money.zero();
        assertTrue(zeroMoney.isZero());
        
        Money nonZeroMoney = Money.of(100);
        assertFalse(nonZeroMoney.isZero());
    }

    @Test
    @DisplayName("Should return correct currency")
    void testGetCurrency() {
        Money money = Money.of(100000);
        assertEquals("COP", money.getCurrency());
    }
}
