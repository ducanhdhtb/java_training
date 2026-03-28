package com.ducanh.javaautomation.solutions.core;

/**
 * Solution 03: Kiểm tra số chẵn lẻ.
 */
public class Solution03EvenOdd {
    public static void main(String[] args) {
        int n = 7;
        if (n % 2 == 0) {
            System.out.println(n + " la so chan");
        } else {
            System.out.println(n + " la so le");
        }
    }
}
