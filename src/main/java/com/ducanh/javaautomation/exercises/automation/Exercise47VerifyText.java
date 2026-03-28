package com.ducanh.javaautomation.exercises.automation;

/**
 * Exercise 47: So sánh expected và actual.
 */
public class Exercise47VerifyText {
    public static boolean verifyText(String actual, String expected) {
        // TODO
        return false;
    }

    public static void main(String[] args) {
        System.out.println(verifyText("Login successful", "Login successful"));
        System.out.println(verifyText("Login failed", "Login successful"));
    }
}
