package com.ducanh.javaautomation.exercises.inheritance;

/**
 * Exercise 38: Tạo LoginPage extends BasePage.
 */
public class Exercise38LoginPageExtendsBasePage {
    static class BasePage {
        void openPage() {
            System.out.println("Open page");
        }

        void waitForPageLoaded() {
            System.out.println("Wait for page loaded");
        }
    }

    static class LoginPage extends BasePage {
        void login() {
            // TODO
        }
    }

    public static void main(String[] args) {
        LoginPage loginPage = new LoginPage();
        loginPage.openPage();
        loginPage.waitForPageLoaded();
        loginPage.login();
    }
}
