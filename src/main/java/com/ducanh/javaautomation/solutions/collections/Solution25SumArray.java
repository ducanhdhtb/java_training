package com.ducanh.javaautomation.solutions.collections;

/**
 * Solution 25: Tính tổng các phần tử trong mảng.
 */
public class Solution25SumArray {
    public static void main(String[] args) {
        int[] numbers = {10, 4, 99, 2, 45};
        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        System.out.println("Tong = " + sum);
    }
}
