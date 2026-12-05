package com.pythonlife.calculator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class CalculatorTest {

    @Test
    public void testAdd() {
        assertEquals(15, App.add(10, 5));
    }

    @Test
    public void testSubtract() {
        assertEquals(5, App.subtract(10, 5));
    }

    @Test
    public void testMultiply() {
        assertEquals(50, App.multiply(10, 5));
    }

    @Test
    public void testDivide() {
        assertEquals(2.0, App.divide(10, 5));
    }

    @Test
    public void testDivideByZero() {
        ArithmeticException exception = assertThrows(
                ArithmeticException.class,
                () -> App.divide(10, 0)
        );

        assertEquals("Cannot divide by zero", exception.getMessage());
    }
}
