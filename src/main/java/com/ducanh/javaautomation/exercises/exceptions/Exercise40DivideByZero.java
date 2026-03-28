package com.ducanh.javaautomation.exercises.exceptions;

/**
 * Exercise 40: Bắt lỗi chia cho 0.
 */
public class Exercise40DivideByZero {
    public static void main(String[] args) {
        try {
            int result = 10 / 0;
            System.out.println(result);
        } catch (Exception e) {
            // TODO: in thông báo lỗi
        }
    }
}
