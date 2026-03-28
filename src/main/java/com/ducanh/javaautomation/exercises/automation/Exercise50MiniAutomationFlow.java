package com.ducanh.javaautomation.exercises.automation;

/**
 * Exercise 50: Tạo mini flow automation.
 */
public class Exercise50MiniAutomationFlow {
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
            // TODO
        }

        void login(String username, String password) {
            // TODO
        }

        boolean verifyResult() {
            // TODO
            return false;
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
