package com.ducanh.javaautomation.solutions.exceptions;

/**
 * Solution 42: Viết method chia 2 số và xử lý exception.
 */
public class Solution42SafeDivideMethod {
    public static int divide(int a, int b) {
        try {
            return a / b;
        } catch (Exception e) {
            System.out.println("Co loi: " + e.getMessage());
            return 0;
        }
    }

    public static void main(String[] args) {
        System.out.println("10 / 2 = " + divide(10, 2));
        System.out.println("10 / 0 = " + divide(10, 0));
    }
}
