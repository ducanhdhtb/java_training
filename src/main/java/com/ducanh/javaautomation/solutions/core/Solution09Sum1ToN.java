package com.ducanh.javaautomation.solutions.core;

/**
 * Solution 09: Tính tổng từ 1 đến n.
 */
public class Solution09Sum1ToN {
    public static void main(String[] args) {
        int n = 100;
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        System.out.println("Tong = " + sum);
    }
}
