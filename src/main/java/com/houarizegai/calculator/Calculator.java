package com.houarizegai.calculator;

/**
 * Calculator engine that performs mathematical operations.
 * Separates calculation logic from UI concerns.
 */
public class Calculator {

    /**
     * Performs a calculation based on two operands and an operator.
     *
     * @param firstNumber  the first operand
     * @param secondNumber the second operand
     * @param operator     the operator (+, -, *, /, %, ^)
     * @return the result of the calculation
     * @throws ArithmeticException if division by zero is attempted
     * @throws IllegalArgumentException if an unsupported operator is provided
     */
    public static double calculate(double firstNumber, double secondNumber, char operator) {
        switch (operator) {
            case '+':
                return firstNumber + secondNumber;
            case '-':
                return firstNumber - secondNumber;
            case '*':
                return firstNumber * secondNumber;
            case '/':
                if (secondNumber == 0) {
                    throw new ArithmeticException("Division by zero");
                }
                return firstNumber / secondNumber;
            case '%':
                if (secondNumber == 0) {
                    throw new ArithmeticException("Modulo by zero");
                }
                return firstNumber % secondNumber;
            case '^':
                return Math.pow(firstNumber, secondNumber);
            default:
                throw new IllegalArgumentException("Unsupported operator: " + operator);
        }
    }

    /**
     * Checks if a given character is a valid operator.
     *
     * @param operator the character to check
     * @return true if the operator is valid, false otherwise
     */
    public static boolean isValidOperator(char operator) {
        return operator == '+' || operator == '-' || operator == '*' ||
               operator == '/' || operator == '%' || operator == '^';
    }
}
