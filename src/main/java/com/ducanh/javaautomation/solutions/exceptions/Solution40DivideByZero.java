package com.ducanh.javaautomation.solutions.exceptions;

/**
 * Solution 40: Bắt lỗi chia cho 0.
 */
public class Solution40DivideByZero {
    public static void main(String[] args) {
        try {
            int result = 10 / 0;
            System.out.println(result);
        } catch (Exception e) {
            System.out.println("Co loi: " + e.getMessage());
        }
    }
}
