package com.ducanh.javaautomation.solutions.oop;

/**
 * Solution 32: Tạo class Calculator.
 */
public class Solution32CalculatorClass {
    static class Calculator {
        int add(int a, int b) {
            return a + b;
        }

        int subtract(int a, int b) {
            return a - b;
        }

        int multiply(int a, int b) {
            return a * b;
        }

        int divide(int a, int b) {
            return a / b;
        }
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        System.out.println(calculator.add(10, 5));
        System.out.println(calculator.subtract(10, 5));
        System.out.println(calculator.multiply(10, 5));
        System.out.println(calculator.divide(10, 5));
    }
}
