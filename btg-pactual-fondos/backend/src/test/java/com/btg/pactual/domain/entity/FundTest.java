package com.btg.pactual.domain.entity;

import com.btg.pactual.domain.valueobject.Money;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para Fund entity.
 */
@DisplayName("Fund Entity Tests")
class FundTest {

    private Fund fund;

    @BeforeEach
    void setUp() {
        fund = Fund.create(
                "FPV_BTG_PACTUAL_RECAUDADORA",
                Money.of(75000),
                "FPV",
                "Fondo de Pensiones Voluntarias - Recaudadora"
        );
    }

    @Test
    @DisplayName("Should create Fund with valid data")
    void testCreateFund() {
        assertNotNull(fund);
        assertEquals("FPV_BTG_PACTUAL_RECAUDADORA", fund.getName());
        assertEquals(Money.of(75000), fund.getMinAmount());
        assertEquals("FPV", fund.getCategory());
        assertTrue(fund.isActive());
    }

    @Test
    @DisplayName("Should throw exception when name is null")
    void testCreateFundWithNullName() {
        assertThrows(IllegalArgumentException.class, () ->
                Fund.create(null, Money.of(75000), "FPV", "Description")
        );
    }

    @Test
    @DisplayName("Should check if amount meets minimum")
    void testMeetsMinimumAmount() {
        assertTrue(fund.meetsMinimumAmount(Money.of(75000)));
        assertTrue(fund.meetsMinimumAmount(Money.of(100000)));
        assertFalse(fund.meetsMinimumAmount(Money.of(50000)));
    }

    @Test
    @DisplayName("Should deactivate fund")
    void testDeactivateFund() {
        fund.deactivate();
        assertFalse(fund.isActive());
    }

    @Test
    @DisplayName("Should activate fund")
    void testActivateFund() {
        fund.deactivate();
        fund.activate();
        assertTrue(fund.isActive());
    }
}
