package com.ducanh.javaautomation.solutions.automation;

/**
 * Solution 47: So sánh expected và actual.
 */
public class Solution47VerifyText {
    public static boolean verifyText(String actual, String expected) {
        return actual.equals(expected);
    }

    public static void main(String[] args) {
        System.out.println(verifyText("Login successful", "Login successful"));
        System.out.println(verifyText("Login failed", "Login successful"));
    }
}
