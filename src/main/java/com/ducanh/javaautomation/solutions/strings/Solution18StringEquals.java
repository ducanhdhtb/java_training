package com.ducanh.javaautomation.solutions.strings;

/**
 * Solution 18: So sánh 2 chuỗi.
 */
public class Solution18StringEquals {
    public static void main(String[] args) {
        String a = "admin";
        String b = "admin";
        if (a.equals(b)) {
            System.out.println("2 chuoi bang nhau");
        } else {
            System.out.println("2 chuoi khac nhau");
        }
    }
}
