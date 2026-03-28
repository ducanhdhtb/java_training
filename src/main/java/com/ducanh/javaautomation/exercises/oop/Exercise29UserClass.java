package com.ducanh.javaautomation.exercises.oop;

/**
 * Exercise 29: Tạo class User với field và method showInfo.
 */
public class Exercise29UserClass {
    static class User {
        String name;
        int age;

        void showInfo() {
            // TODO: in name và age
        }
    }

    public static void main(String[] args) {
        User user = new User();
        user.name = "Duc Anh";
        user.age = 25;
        user.showInfo();
    }
}
