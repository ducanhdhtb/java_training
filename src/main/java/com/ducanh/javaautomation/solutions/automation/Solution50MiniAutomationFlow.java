package com.ducanh.javaautomation.solutions.automation;

/**
 * Solution 50: Tạo mini flow automation.
 */
public class Solution50MiniAutomationFlow {
    static class BaseTest {
        void setup() {
            System.out.println("Setup driver");
        }

        void tearDown() {
            System.out.println("Close driver");
        }
    }

    static class LoginPage {
        void openPage() {
            System.out.println("Open login page");
        }

        void login(String username, String password) {
            System.out.println("Login with username: " + username + ", password: " + password);
        }

        boolean verifyResult() {
            return true;
        }
    }

    public static void main(String[] args) {
        BaseTest baseTest = new BaseTest();
        LoginPage loginPage = new LoginPage();

        baseTest.setup();
        loginPage.openPage();
        loginPage.login("admin", "123456");
        System.out.println("PASS? " + loginPage.verifyResult());
        baseTest.tearDown();
    }
}
