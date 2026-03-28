package com.ducanh.javaautomation.solutions.methods;

/**
 * Solution 12: Viết method kiểm tra số chẵn.
 */
public class Solution12IsEvenMethod {
    public static boolean isEven(int n) {
        return n % 2 == 0;
    }

    public static void main(String[] args) {
        System.out.println("8 chan? " + isEven(8));
    }
}
