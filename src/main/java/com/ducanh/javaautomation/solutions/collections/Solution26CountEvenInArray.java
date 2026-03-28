package com.ducanh.javaautomation.solutions.collections;

/**
 * Solution 26: Đếm số chẵn trong mảng.
 */
public class Solution26CountEvenInArray {
    public static void main(String[] args) {
        int[] numbers = {10, 4, 99, 2, 45};
        int count = 0;
        for (int number : numbers) {
            if (number % 2 == 0) {
                count++;
            }
        }
        System.out.println("So luong so chan = " + count);
    }
}
