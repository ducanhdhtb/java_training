package com.ducanh.javaautomation.exercises.inheritance;

/**
 * Exercise 39: Tạo DashboardPage extends BasePage.
 */
public class Exercise39DashboardPageExtendsBasePage {
    static class BasePage {
        void openPage() {
            System.out.println("Open page");
        }

        void waitForPageLoaded() {
            System.out.println("Wait for page loaded");
        }
    }

    static class DashboardPage extends BasePage {
        boolean verifyDashboard() {
            // TODO
            return false;
        }
    }

    public static void main(String[] args) {
        DashboardPage dashboardPage = new DashboardPage();
        dashboardPage.openPage();
        dashboardPage.waitForPageLoaded();
        System.out.println("Dashboard displayed? " + dashboardPage.verifyDashboard());
    }
}
