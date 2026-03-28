package com.ducanh.javaautomation.solutions.automation;

/**
 * Solution 49: Tạo BaseTest.
 */
public class Solution49BaseTest {
    static class BaseTest {
        void setup() {
            System.out.println("Setup driver");
        }

        void tearDown() {
            System.out.println("Close driver");
        }
    }

    public static void main(String[] args) {
        BaseTest baseTest = new BaseTest();
        baseTest.setup();
        System.out.println("Run test case here");
        baseTest.tearDown();
    }
}
