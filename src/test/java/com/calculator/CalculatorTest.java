package com.calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    void testAdd() {
        assertEquals(15.0, calculator.add(10.0, 5.0), 1e-6);
    }

    @Test
    void testSubtract() {
        assertEquals(5.0, calculator.subtract(10.0, 5.0), 1e-6);
    }

    @Test
    void testMultiply() {
        assertEquals(50.0, calculator.multiply(10.0, 5.0), 1e-6);
    }

    @Test
    void testDivide() {
        assertEquals(2.0, calculator.divide(10.0, 5.0), 1e-6);
    }

    @Test
    void testDivideByZero() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(10.0, 0.0));
    }

    @Test
    void testPercentage() {
        assertEquals(50.0, calculator.percentage(250.0, 20.0), 1e-6);
    }
}
