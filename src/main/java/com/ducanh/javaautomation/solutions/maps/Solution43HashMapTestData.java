package com.ducanh.javaautomation.solutions.maps;

import java.util.HashMap;

/**
 * Solution 43: Tạo HashMap lưu test data.
 */
public class Solution43HashMapTestData {
    public static void main(String[] args) {
        HashMap<String, String> testData = new HashMap<>();
        testData.put("username", "admin");
        testData.put("password", "123456");
        testData.put("role", "admin");

        System.out.println("username = " + testData.get("username"));
        System.out.println("password = " + testData.get("password"));
        System.out.println("role = " + testData.get("role"));
    }
}
