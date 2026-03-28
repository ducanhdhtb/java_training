package com.ducanh.javaautomation.solutions.oop;

/**
 * Solution 29: Tạo class User với field và method showInfo.
 */
public class Solution29UserClass {
    static class User {
        String name;
        int age;

        void showInfo() {
            System.out.println("Name: " + name + ", Age: " + age);
        }
    }

    public static void main(String[] args) {
        User user = new User();
        user.name = "Duc Anh";
        user.age = 25;
        user.showInfo();
    }
}
