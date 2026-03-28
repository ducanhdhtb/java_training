package com.ducanh.javaautomation.solutions.automation;

/**
 * Solution 46: Mô phỏng login test.
 */
public class Solution46MockLoginTest {
    static class LoginPage {
        void enterUsername(String username) {
            System.out.println("Enter username: " + username);
        }

        void enterPassword(String password) {
            System.out.println("Enter password: " + password);
        }

        void clickLogin() {
            System.out.println("Click login button");
        }

        String getMessage() {
            return "Login successful";
        }
    }

    public static void main(String[] args) {
        LoginPage loginPage = new LoginPage();
        loginPage.enterUsername("admin");
        loginPage.enterPassword("123456");
        loginPage.clickLogin();
        System.out.println("Message: " + loginPage.getMessage());
    }
}
