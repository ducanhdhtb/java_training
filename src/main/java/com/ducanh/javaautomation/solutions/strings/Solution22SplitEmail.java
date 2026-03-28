package com.ducanh.javaautomation.solutions.strings;

/**
 * Solution 22: Tách email.
 */
public class Solution22SplitEmail {
    public static void main(String[] args) {
        String email = "test@gmail.com";
        String[] parts = email.split("@");
        System.out.println("Username: " + parts[0]);
        System.out.println("Domain: " + parts[1]);
    }
}
