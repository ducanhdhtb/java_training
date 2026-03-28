package com.ducanh.javaautomation.solutions.methods;

/**
 * Solution 13: Viết method tìm max.
 */
public class Solution13MaxMethod {
    public static int max(int a, int b) {
        return a > b ? a : b;
    }

    public static void main(String[] args) {
        System.out.println("Max = " + max(12, 19));
    }
}
