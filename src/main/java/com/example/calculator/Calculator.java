package com.example.calculator;

/**
 * A simple Calculator class demonstrating basic arithmetic operations.
 * This class is designed to showcase mutation testing concepts with Pitest.
 * 
 * Mutation testing helps identify weaknesses in test suites by introducing
 * small changes (mutations) to the code and checking if tests catch them.
 */
public class Calculator {


    public int add(int a, int b) {
        return a + b;
    }


    public int subtract(int a, int b) {
        return a - b;
    }


    public int multiply(int a, int b) {
        return a * b;
    }

  
    public double divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return (double) a / b;
    }

  
    public int modulus(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot modulo by zero");
        }
        return a % b;
    }

    public double power(double base, double exponent) {
        return Math.pow(base, exponent);
    }


    public int max(int a, int b) {
        return Math.max(a, b);
    }


    public int min(int a, int b) {
        return Math.min(a, b);
    }


    public boolean isPositive(int number) {
        return number > 0;
    }

  
    public int absoluteValue(int number) {
        if (number < 0) {
            return -number;
        }
        return number;
    }
}