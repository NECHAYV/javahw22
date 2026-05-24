package org.exemple.democalculatortest;


import org.exemple.democalculatortest.service.CalculatorService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorServiceTest {

    private final CalculatorService calculatorService = new CalculatorService();

    @Test
    void addShouldReturnSum() {
        assertEquals(8, calculatorService.add(3, 5));
        assertEquals(-2, calculatorService.add(-4, 2));
    }

    @Test
    void subtractShouldReturnDifference() {
        assertEquals(2, calculatorService.subtract(7, 5));
        assertEquals(-10, calculatorService.subtract(-5, 5));
    }

    @Test
    void multiplyShouldReturnProduct() {
        assertEquals(20, calculatorService.multiply(4, 5));
        assertEquals(-6, calculatorService.multiply(2, -3));
    }

    @Test
    void divideShouldReturnQuotient() {
        assertEquals(2.0, calculatorService.divide(10, 5));
        assertEquals(0.5, calculatorService.divide(1, 2));
    }

    @Test
    void divideByZeroShouldThrowException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> calculatorService.divide(5, 0));
        assertEquals("Деление на ноль невозможно", exception.getMessage());
    }

    // --- Параметризованные тесты ---

    @ParameterizedTest
    @CsvSource({"3,5,8", "-4,2,-2", "0,0,0"})
    void parameterizedAddTest(int num1, int num2, int expected) {
        assertEquals(expected, calculatorService.add(num1, num2));
    }

    @ParameterizedTest
    @CsvSource({"7,5,2", "-5,5,-10", "0,3,-3"})
    void parameterizedSubtractTest(int num1, int num2, int expected) {
        assertEquals(expected, calculatorService.subtract(num1, num2));
    }

    @ParameterizedTest
    @CsvSource({"4,5,20", "2,-3,-6", "0,5,0"})
    void parameterizedMultiplyTest(int num1, int num2, int expected) {
        assertEquals(expected, calculatorService.multiply(num1, num2));
    }

    @ParameterizedTest
    @CsvSource({"10,5,2.0", "1,2,0.5", "7,2,3.5"})
    void parameterizedDivideTest(int num1, int num2, double expected) {
        assertEquals(expected, calculatorService.divide(num1, num2));
    }
}
