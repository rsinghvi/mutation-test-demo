package com.example.calculator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Comprehensive test suite for the Calculator class.
 * 
 * This test class demonstrates how to write effective tests for mutation testing.
 * Each test method covers different scenarios and edge cases to ensure mutations
 * are properly detected and killed.
 * 
 * Mutation testing will introduce changes like:
 * - Changing operators (+ to -, * to /, etc.)
 * - Modifying conditionals (> to >=, == to !=, etc.)
 * - Altering constants and return values
 * 
 * Good tests should catch these mutations and fail when the code is changed.
 */
@DisplayName("Calculator Tests")
class CalculatorTest {
    
    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    @DisplayName("Addition operations")
    void testAdd() {
        // Test positive numbers
        assertEquals(5, calculator.add(2, 3));
        assertEquals(10, calculator.add(7, 3));
        
        // Test with negative numbers
        assertEquals(-1, calculator.add(-2, 1));
        assertEquals(-5, calculator.add(-2, -3));
        
        // Test with zero
        assertEquals(2, calculator.add(2, 0));
        assertEquals(3, calculator.add(0, 3));
        assertEquals(0, calculator.add(0, 0));
        
        // Test edge cases
        assertEquals(Integer.MAX_VALUE, calculator.add(Integer.MAX_VALUE, 0));
    }

    @Test
    @DisplayName("Subtraction operations")
    void testSubtract() {
        // Test positive numbers
        assertEquals(1, calculator.subtract(3, 2));
        assertEquals(4, calculator.subtract(7, 3));
        
        // Test with negative numbers
        assertEquals(-3, calculator.subtract(-2, 1));
        assertEquals(1, calculator.subtract(-2, -3));
        
        // Test with zero
        assertEquals(3, calculator.subtract(3, 0));
        assertEquals(-3, calculator.subtract(0, 3));
        assertEquals(0, calculator.subtract(0, 0));
        
        // Test same numbers
        assertEquals(0, calculator.subtract(5, 5));
    }

    @Test
    @DisplayName("Multiplication operations")
    void testMultiply() {
        // Test positive numbers
        assertEquals(6, calculator.multiply(2, 3));
        assertEquals(21, calculator.multiply(7, 3));
        
        // Test with negative numbers
        assertEquals(-2, calculator.multiply(-1, 2));
        assertEquals(6, calculator.multiply(-2, -3));
        
        // Test with zero
        assertEquals(0, calculator.multiply(10, 0));
        assertEquals(0, calculator.multiply(0, 5));
        assertEquals(0, calculator.multiply(-5, 0));
        
        // Test with one
        assertEquals(5, calculator.multiply(5, 1));
        assertEquals(-3, calculator.multiply(-3, 1));
    }

    @Test
    @DisplayName("Division operations")
    void testDivide() {
        // Test normal division
        assertEquals(2.0, calculator.divide(6, 3));
        assertEquals(1.5, calculator.divide(3, 2));
        assertEquals(4.0, calculator.divide(4, 1));
        
        // Test with negative numbers
        assertEquals(-2.0, calculator.divide(-4, 2));
        assertEquals(-2.0, calculator.divide(4, -2));
        assertEquals(2.0, calculator.divide(-4, -2));
        
        // Test division by one
        assertEquals(5.0, calculator.divide(5, 1));
        assertEquals(-3.0, calculator.divide(-3, 1));
        
        // Test large numbers
        double result = (double) Integer.MAX_VALUE / (double) Integer.MAX_VALUE;
        assertEquals(result, calculator.divide(Integer.MAX_VALUE, Integer.MAX_VALUE));
        
        // Test division by zero
        Exception exception = assertThrows(IllegalArgumentException.class,
                () -> calculator.divide(1, 0));
        assertEquals("Cannot divide by zero", exception.getMessage());
        
        assertThrows(IllegalArgumentException.class,
                () -> calculator.divide(-5, 0));
    }

    @Test
    @DisplayName("Modulus operations")
    void testModulus() {
        // Test normal modulus
        assertEquals(1, calculator.modulus(10, 3));
        assertEquals(0, calculator.modulus(10, 2));
        assertEquals(2, calculator.modulus(8, 3));
        
        // Test with negative numbers
        assertEquals(-1, calculator.modulus(-10, 3));
        assertEquals(1, calculator.modulus(10, -3));
        
        // Test modulus by one
        assertEquals(0, calculator.modulus(5, 1));
        assertEquals(0, calculator.modulus(-3, 1));
        
        // Test modulus by zero
        assertThrows(IllegalArgumentException.class, 
                () -> calculator.modulus(10, 0));
        assertThrows(IllegalArgumentException.class, 
                () -> calculator.modulus(-5, 0));
    }

    @Test
    @DisplayName("Power operations")
    void testPower() {
        // Test normal powers
        assertEquals(8.0, calculator.power(2, 3));
        assertEquals(25.0, calculator.power(5, 2));
        
        // Test power of zero
        assertEquals(1.0, calculator.power(5, 0));
        assertEquals(1.0, calculator.power(-3, 0));
        
        // Test negative exponents
        assertEquals(0.25, calculator.power(2, -2));
        assertEquals(0.2, calculator.power(5, -1));
        
        // Test power of one
        assertEquals(1.0, calculator.power(1, 100));
        assertEquals(5.0, calculator.power(5, 1));
        
        // Test base zero
        assertEquals(0.0, calculator.power(0, 5));
    }

    @Test
    @DisplayName("Maximum value operations")
    void testMax() {
        // Test positive numbers
        assertEquals(5, calculator.max(3, 5));
        assertEquals(5, calculator.max(5, 3));
        
        // Test negative numbers
        assertEquals(-1, calculator.max(-3, -1));
        assertEquals(-1, calculator.max(-1, -3));
        
        // Test mixed positive and negative
        assertEquals(3, calculator.max(-5, 3));
        assertEquals(0, calculator.max(-1, 0));
        
        // Test equal numbers
        assertEquals(5, calculator.max(5, 5));
        assertEquals(-2, calculator.max(-2, -2));
        
        // Test extreme values
        assertEquals(Integer.MAX_VALUE, calculator.max(Integer.MIN_VALUE, Integer.MAX_VALUE));
        assertEquals(0, calculator.max(Integer.MIN_VALUE, 0));
    }

    @Test
    @DisplayName("Minimum value operations")
    void testMin() {
        // Test positive numbers
        assertEquals(3, calculator.min(3, 5));
        assertEquals(3, calculator.min(5, 3));
        
        // Test negative numbers
        assertEquals(-3, calculator.min(-3, -1));
        assertEquals(-3, calculator.min(-1, -3));
        
        // Test mixed positive and negative
        assertEquals(-5, calculator.min(-5, 3));
        assertEquals(-1, calculator.min(-1, 0));
        
        // Test equal numbers
        assertEquals(5, calculator.min(5, 5));
        assertEquals(-2, calculator.min(-2, -2));
        
        // Test extreme values
        assertEquals(Integer.MIN_VALUE, calculator.min(Integer.MIN_VALUE, Integer.MAX_VALUE));
        assertEquals(Integer.MIN_VALUE, calculator.min(0, Integer.MIN_VALUE));
    }

    @Test
    @DisplayName("Positive number check")
    void testIsPositive() {
        // Test positive numbers
        assertTrue(calculator.isPositive(1));
        assertTrue(calculator.isPositive(100));
        assertTrue(calculator.isPositive(Integer.MAX_VALUE));
        
        // Test zero and negative numbers
        assertFalse(calculator.isPositive(0));
        assertFalse(calculator.isPositive(-1));
        assertFalse(calculator.isPositive(-100));
        assertFalse(calculator.isPositive(Integer.MIN_VALUE));
    }

    @Test
    @DisplayName("Absolute value operations")
    void testAbsoluteValue() {
        // Test positive numbers
        assertEquals(5, calculator.absoluteValue(5));
        assertEquals(1, calculator.absoluteValue(1));
        assertEquals(Integer.MAX_VALUE, calculator.absoluteValue(Integer.MAX_VALUE));
        
        // Test negative numbers
        assertEquals(5, calculator.absoluteValue(-5));
        assertEquals(1, calculator.absoluteValue(-1));
        assertEquals(100, calculator.absoluteValue(-100));
        
        // Test zero
        assertEquals(0, calculator.absoluteValue(0));
        
        // Note: Integer.MIN_VALUE absolute value would overflow, 
        // but our implementation handles it as expected in Java
        assertEquals(Integer.MIN_VALUE, calculator.absoluteValue(Integer.MIN_VALUE));
    }
}