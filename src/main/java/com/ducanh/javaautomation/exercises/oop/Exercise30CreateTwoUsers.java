package com.ducanh.javaautomation.exercises.oop;

/**
 * Exercise 30: Tạo 2 object từ class User.
 */
public class Exercise30CreateTwoUsers {
    static class User {
        String name;
        int age;

        void showInfo() {
            // TODO
        }
    }

    public static void main(String[] args) {
        User user1 = new User();
        user1.name = "Alice";
        user1.age = 21;

        User user2 = new User();
        user2.name = "Bob";
        user2.age = 22;

        // TODO: gọi showInfo cho 2 object
    }
}
