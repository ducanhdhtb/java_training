package com.ducanh.javaautomation.exercises.oop;

/**
 * Exercise 34: Tạo class LoginPage kiểu automation.
 */
public class Exercise34LoginPageClass {
    static class LoginPage {
        void openPage() {
            // TODO
        }

        void enterUsername(String user) {
            // TODO
        }

        void enterPassword(String pass) {
            // TODO
        }

        void clickLogin() {
            // TODO
        }
    }

    public static void main(String[] args) {
        LoginPage loginPage = new LoginPage();
        loginPage.openPage();
        loginPage.enterUsername("admin");
        loginPage.enterPassword("123456");
        loginPage.clickLogin();
    }
}
