package com.ducanh.javaautomation.solutions.inheritance;

/**
 * Solution 37: Tạo class BasePage.
 */
public class Solution37BasePage {
    static class BasePage {
        void openPage() {
            System.out.println("Open page");
        }

        void waitForPageLoaded() {
            System.out.println("Wait for page loaded");
        }
    }

    public static void main(String[] args) {
        BasePage basePage = new BasePage();
        basePage.openPage();
        basePage.waitForPageLoaded();
    }
}
