package com.ducanh.javaautomation.solutions.oop;

/**
 * Solution 34: Tạo class LoginPage kiểu automation.
 */
public class Solution34LoginPageClass {
    static class LoginPage {
        void openPage() {
            System.out.println("Open login page");
        }

        void enterUsername(String user) {
            System.out.println("Enter username: " + user);
        }

        void enterPassword(String pass) {
            System.out.println("Enter password: " + pass);
        }

        void clickLogin() {
            System.out.println("Click login");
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
