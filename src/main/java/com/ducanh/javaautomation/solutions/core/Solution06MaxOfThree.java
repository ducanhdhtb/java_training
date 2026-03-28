package com.ducanh.javaautomation.solutions.core;

/**
 * Solution 06: Tìm số lớn nhất trong 3 số.
 */
public class Solution06MaxOfThree {
    public static void main(String[] args) {
        int a = 12;
        int b = 19;
        int c = 3;
        int max = a;
        if (b > max) {
            max = b;
        }
        if (c > max) {
            max = c;
        }
        System.out.println("So lon nhat la: " + max);
    }
}
