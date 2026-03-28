package com.ducanh.javaautomation.solutions.core;

/**
 * Solution 08: In số chẵn từ 1 đến 20.
 */
public class Solution08EvenNumbers1To20 {
    public static void main(String[] args) {
        for (int i = 1; i <= 20; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }
    }
}
