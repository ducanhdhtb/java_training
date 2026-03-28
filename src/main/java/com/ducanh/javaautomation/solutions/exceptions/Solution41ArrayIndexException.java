package com.ducanh.javaautomation.solutions.exceptions;

/**
 * Solution 41: Bắt lỗi truy cập index không tồn tại.
 */
public class Solution41ArrayIndexException {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3};
        try {
            System.out.println(numbers[5]);
        } catch (Exception e) {
            System.out.println("Co loi: " + e.getMessage());
        }
    }
}
