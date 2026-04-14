package org.wulfe.calculator.models;

import java.util.Stack;

public class CalculatorModel {
    private Stack<Double> numbers = new Stack<Double>();
    private Stack<String> operators = new Stack<>();

    private int getPriority(String operator) {
        if (operator.equals("+") || operator.equals("-")) {
            return 1;
        }
        else if (operator.equals("*") || operator.equals("/")) {
            return 2;
        }
        else {
            return 0;
        }
    }

    private double applyOperator(double a, double b, String op) {
        return switch (op) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            case "/" -> {
                if (b == 0) {
                    throw new ArithmeticException("Division by zero");
                }
                yield a / b;
            }
            default -> 0;
        };
    }

    public void processInput(double input, String operator) {
            numbers.push(input);

            while (!operators.empty() && getPriority(operators.peek()) >= getPriority(operator)) {
                String lastOperator = operators.pop();
                double b = numbers.pop();
                double a = numbers.pop();
                double result = applyOperator(a, b, lastOperator);
                numbers.push(result);
            }
            operators.push(operator);
    }

    public double processEquals(double input) {
        numbers.push(input);
        while (!operators.isEmpty()) {
            String lastOperator = operators.pop();
            double b = numbers.pop();
            double a = numbers.pop();
            double result = applyOperator(a, b, lastOperator);
            numbers.push(result);
        }
        return numbers.pop();
    }

    public void clear() {
        numbers.clear();
        operators.clear();
    }
}
