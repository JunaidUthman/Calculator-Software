package com.calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorTest {

    private static final double DELTA = 1e-6;

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    void testAdd() {
        assertEquals(15.0, calculator.add(10.0, 5.0), DELTA);
    }

    @Test
    void testSubtract() {
        assertEquals(5.0, calculator.subtract(10.0, 5.0), DELTA);
    }

    @Test
    void testMultiply() {
        assertEquals(50.0, calculator.multiply(10.0, 5.0), DELTA);
    }

    @Test
    void testDivide() {
        assertEquals(2.0, calculator.divide(10.0, 5.0), DELTA);
    }

    @Test
    @DisplayName("percentage(total, percent) returns percent percent of total")
    void testPercentage() {
        assertEquals(50.0, calculator.percentage(250.0, 20.0), DELTA);
    }

    @ParameterizedTest(name = "{1}% of {0} = {2}")
    @CsvSource({
            "250.0, 20.0, 50.0",
            "100.0, 100.0, 100.0",
            "200.0, 0.0, 0.0",
            "50.0, 10.0, 5.0",
            "1000.0, 12.5, 125.0"
    })
    void testPercentageParameterized(double total, double percent, double expected) {
        assertEquals(expected, calculator.percentage(total, percent), DELTA);
    }

    @Test
    @DisplayName("percentage of a negative total is negative")
    void testPercentageNegativeTotal() {
        assertEquals(-50.0, calculator.percentage(-250.0, 20.0), DELTA);
    }

    @Test
    @DisplayName("divide by zero throws IllegalArgumentException")
    void testDivideByZeroThrows() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> calculator.divide(10.0, 0.0));
        assertEquals("Cannot divide by zero", ex.getMessage());
    }

    @Test
    @DisplayName("power with positive exponent")
    void testPowerPositiveExponent() {
        assertEquals(8.0, calculator.power(2.0, 3), DELTA);
    }

    @Test
    @DisplayName("power with zero exponent returns 1")
    void testPowerZeroExponent() {
        assertEquals(1.0, calculator.power(5.0, 0), DELTA);
    }

    @Test
    @DisplayName("power with negative exponent returns reciprocal")
    void testPowerNegativeExponent() {
        assertEquals(0.25, calculator.power(2.0, -2), DELTA);
    }
}