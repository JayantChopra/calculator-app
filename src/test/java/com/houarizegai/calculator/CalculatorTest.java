package com.houarizegai.calculator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    @ParameterizedTest
    @CsvSource({
            "3,5,+,8",
            "2,8,-,-6",
            "44.5,10,*,445",
            "320,5,/,64",
            "3,5,%,3",
            "5,3,^,125",
            "0,0,+,0",
            "-5,3,+,-2",
            "-5,-3,-,-2",
            "10.5,2.5,+,13.0",
            "100,10,/,10",
            "2,8,^,256"
    })
    void testBasicCalculations(double firstNumber, double secondNumber, char operator, double expectedResult) {
        assertEquals(expectedResult, Calculator.calculate(firstNumber, secondNumber, operator), 0.0001);
    }

    @Test
    void testDivisionByZero() {
        ArithmeticException exception = assertThrows(ArithmeticException.class, () ->
                Calculator.calculate(10, 0, '/')
        );
        assertEquals("Division by zero", exception.getMessage());
    }

    @Test
    void testModuloByZero() {
        ArithmeticException exception = assertThrows(ArithmeticException.class, () ->
                Calculator.calculate(10, 0, '%')
        );
        assertEquals("Modulo by zero", exception.getMessage());
    }

    @Test
    void testUnsupportedOperator() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
                Calculator.calculate(5, 3, '&')
        );
        assertTrue(exception.getMessage().contains("Unsupported operator"));
    }

    @Test
    void testPowerWithNegativeExponent() {
        double result = Calculator.calculate(2, -3, '^');
        assertEquals(0.125, result, 0.0001);
    }

    @Test
    void testPowerWithZeroExponent() {
        double result = Calculator.calculate(5, 0, '^');
        assertEquals(1.0, result, 0.0001);
    }

    @Test
    void testIsValidOperator() {
        assertTrue(Calculator.isValidOperator('+'));
        assertTrue(Calculator.isValidOperator('-'));
        assertTrue(Calculator.isValidOperator('*'));
        assertTrue(Calculator.isValidOperator('/'));
        assertTrue(Calculator.isValidOperator('%'));
        assertTrue(Calculator.isValidOperator('^'));

        assertFalse(Calculator.isValidOperator('&'));
        assertFalse(Calculator.isValidOperator('!'));
        assertFalse(Calculator.isValidOperator('='));
        assertFalse(Calculator.isValidOperator('a'));
    }

    @Test
    void testLargeNumbers() {
        double result = Calculator.calculate(1000000, 2000000, '+');
        assertEquals(3000000, result, 0.0001);
    }

    @Test
    void testVerySmallNumbers() {
        double result = Calculator.calculate(0.0001, 0.0002, '+');
        assertEquals(0.0003, result, 0.00001);
    }

    @Test
    void testNegativeResults() {
        double result = Calculator.calculate(5, 10, '-');
        assertEquals(-5, result, 0.0001);
    }
}
