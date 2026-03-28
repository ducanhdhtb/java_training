package com.ducanh.javaautomation.exercises.automation;

/**
 * Exercise 49: Tạo BaseTest.
 */
public class Exercise49BaseTest {
    static class BaseTest {
        void setup() {
            // TODO
        }

        void tearDown() {
            // TODO
        }
    }

    public static void main(String[] args) {
        BaseTest baseTest = new BaseTest();
        baseTest.setup();
        System.out.println("Run test case here");
        baseTest.tearDown();
    }
}
