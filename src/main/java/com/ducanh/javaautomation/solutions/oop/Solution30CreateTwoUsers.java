package com.ducanh.javaautomation.solutions.oop;

/**
 * Solution 30: Tạo 2 object từ class User.
 */
public class Solution30CreateTwoUsers {
    static class User {
        String name;
        int age;

        void showInfo() {
            System.out.println("Name: " + name + ", Age: " + age);
        }
    }

    public static void main(String[] args) {
        User user1 = new User();
        user1.name = "Alice";
        user1.age = 21;

        User user2 = new User();
        user2.name = "Bob";
        user2.age = 22;

        user1.showInfo();
        user2.showInfo();
    }
}
