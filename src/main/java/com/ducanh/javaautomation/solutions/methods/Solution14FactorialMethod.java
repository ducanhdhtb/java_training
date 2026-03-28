package com.ducanh.javaautomation.solutions.methods;

/**
 * Solution 14: Viết method tính giai thừa.
 */
public class Solution14FactorialMethod {
    public static int factorial(int n) {
        int result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println("5! = " + factorial(5));
    }
}
