package com.esprit.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CalculatorServiceTest {

    private final CalculatorService calculator = new CalculatorService();

    @Test
    void addReturnsTheSum() {
        assertEquals(5, calculator.add(2, 3));
    }

    @Test
    void addHandlesNegativeNumbers() {
        assertEquals(-1, calculator.add(2, -3));
    }

    @Test
    void divideReturnsTheQuotient() {
        assertEquals(4, calculator.divide(12, 3));
    }

    @Test
    void divideByZeroThrowsAnException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(1, 0));
    }

    @Test
    void isEvenDetectsEvenAndOddNumbers() {
        assertTrue(calculator.isEven(4));
        assertFalse(calculator.isEven(7));
    }
}
