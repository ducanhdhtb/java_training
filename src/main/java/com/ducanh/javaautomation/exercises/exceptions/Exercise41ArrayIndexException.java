package com.ducanh.javaautomation.exercises.exceptions;

/**
 * Exercise 41: Bắt lỗi truy cập index không tồn tại.
 */
public class Exercise41ArrayIndexException {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3};
        try {
            System.out.println(numbers[5]);
        } catch (Exception e) {
            // TODO: in thông báo lỗi
        }
    }
}
