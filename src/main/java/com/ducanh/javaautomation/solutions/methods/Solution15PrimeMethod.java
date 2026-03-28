package com.ducanh.javaautomation.solutions.methods;

/**
 * Solution 15: Viết method kiểm tra số nguyên tố.
 */
public class Solution15PrimeMethod {
    public static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println("11 prime? " + isPrime(11));
    }
}
