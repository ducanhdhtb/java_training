package com.ducanh.javaautomation.solutions.maps;

import java.util.HashMap;

/**
 * Solution 44: Kiểm tra key có tồn tại trong map không.
 */
public class Solution44CheckKeyExists {
    public static void main(String[] args) {
        HashMap<String, String> testData = new HashMap<>();
        testData.put("username", "admin");
        System.out.println("Contains username? " + testData.containsKey("username"));
    }
}
