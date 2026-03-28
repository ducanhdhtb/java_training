package com.ducanh.javaautomation.solutions.maps;

import java.util.HashMap;
import java.util.Map;

/**
 * Solution 45: In toàn bộ key và value trong map.
 */
public class Solution45PrintMapEntries {
    public static void main(String[] args) {
        HashMap<String, String> testData = new HashMap<>();
        testData.put("username", "admin");
        testData.put("password", "123456");
        testData.put("role", "admin");

        for (Map.Entry<String, String> entry : testData.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
    }
}
