package com.ducanh.javaautomation.solutions.collections;

/**
 * Solution 24: Tìm phần tử lớn nhất trong mảng.
 */
public class Solution24MaxInArray {
    public static void main(String[] args) {
        int[] numbers = {10, 4, 99, 2, 45};
        int max = numbers[0];
        for (int number : numbers) {
            if (number > max) {
                max = number;
            }
        }
        System.out.println("Max = " + max);
    }
}
