package com.ducanh.javaautomation.solutions.core;

/**
 * Solution 04: Kiểm tra số dương âm hoặc bằng 0.
 */
public class Solution04PositiveNegativeZero {
    public static void main(String[] args) {
        int n = -5;
        if (n > 0) {
            System.out.println(n + " la so duong");
        } else if (n < 0) {
            System.out.println(n + " la so am");
        } else {
            System.out.println("n bang 0");
        }
    }
}
