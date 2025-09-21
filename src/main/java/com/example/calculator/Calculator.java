package com.example.calculator;

/**
 * A simple Calculator class demonstrating basic arithmetic operations.
 * This class is designed to showcase mutation testing concepts with Pitest.
 * 
 * Mutation testing helps identify weaknesses in test suites by introducing
 * small changes (mutations) to the code and checking if tests catch them.
 */
public class Calculator {

    /**
     * Adds two integers.
     * 
     * @param a first operand
     * @param b second operand
     * @return sum of a and b
     */
    public int add(int a, int b) {
        return a + b;
    }

    /**
     * Subtracts the second integer from the first.
     * 
     * @param a first operand (minuend)
     * @param b second operand (subtrahend)
     * @return difference of a and b
     */
    public int subtract(int a, int b) {
        return a - b;
    }

    /**
     * Multiplies two integers.
     * 
     * @param a first operand
     * @param b second operand
     * @return product of a and b
     */
    public int multiply(int a, int b) {
        return a * b;
    }

    /**
     * Divides the first integer by the second.
     * 
     * @param a dividend
     * @param b divisor
     * @return quotient as double
     * @throws IllegalArgumentException if divisor is zero
     */
    public double divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return (double) a / b;
    }

    /**
     * Calculates the remainder of integer division.
     * 
     * @param a dividend
     * @param b divisor
     * @return remainder of a divided by b
     * @throws IllegalArgumentException if divisor is zero
     */
    public int modulus(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot modulo by zero");
        }
        return a % b;
    }

    /**
     * Raises base to the power of exponent.
     * 
     * @param base the base number
     * @param exponent the exponent
     * @return base raised to the power of exponent
     */
    public double power(double base, double exponent) {
        return Math.pow(base, exponent);
    }

    /**
     * Returns the maximum of two integers.
     * 
     * @param a first integer
     * @param b second integer
     * @return the larger of a and b
     */
    public int max(int a, int b) {
        return Math.max(a, b);
    }

    /**
     * Returns the minimum of two integers.
     * 
     * @param a first integer
     * @param b second integer
     * @return the smaller of a and b
     */
    public int min(int a, int b) {
        return Math.min(a, b);
    }

    /**
     * Checks if a number is positive.
     * This method demonstrates conditional logic for mutation testing.
     * 
     * @param number the number to check
     * @return true if number is greater than zero, false otherwise
     */
    public boolean isPositive(int number) {
        return number > 0;
    }

    /**
     * Calculates the absolute value of an integer.
     * This method shows how mutation testing can catch logic errors.
     * 
     * @param number the input number
     * @return absolute value of the number
     */
    public int absoluteValue(int number) {
        if (number < 0) {
            return -number;
        }
        return number;
    }
}