package com.ducanh.javaautomation.solutions.collections;

import java.util.ArrayList;

/**
 * Solution 28: Kiểm tra ArrayList có chứa admin hay không.
 */
public class Solution28ArrayListContains {
    public static void main(String[] args) {
        ArrayList<String> usernames = new ArrayList<>();
        usernames.add("tester");
        usernames.add("guest");
        usernames.add("admin");
        System.out.println("Contains admin? " + usernames.contains("admin"));
    }
}
