package com.ducanh.javaautomation.exercises.automation;

/**
 * Exercise 46: Mô phỏng login test.
 */
public class Exercise46MockLoginTest {
    static class LoginPage {
        void enterUsername(String username) {
            // TODO
        }

        void enterPassword(String password) {
            // TODO
        }

        void clickLogin() {
            // TODO
        }

        String getMessage() {
            // TODO
            return "";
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
