package com.ducanh.javaautomation.exercises.exceptions;

/**
 * Exercise 42: Viết method chia 2 số và xử lý exception.
 */
public class Exercise42SafeDivideMethod {
    public static int divide(int a, int b) {
        // TODO: xử lý khi b = 0
        return 0;
    }

    public static void main(String[] args) {
        System.out.println("10 / 2 = " + divide(10, 2));
        System.out.println("10 / 0 = " + divide(10, 0));
    }
}
