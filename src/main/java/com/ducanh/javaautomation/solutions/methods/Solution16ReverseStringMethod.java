package com.ducanh.javaautomation.solutions.methods;

/**
 * Solution 16: Viết method đảo chuỗi.
 */
public class Solution16ReverseStringMethod {
    public static String reverse(String s) {
        String result = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            result += s.charAt(i);
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(reverse("automation"));
    }
}
