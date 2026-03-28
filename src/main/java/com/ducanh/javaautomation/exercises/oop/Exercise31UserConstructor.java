package com.ducanh.javaautomation.exercises.oop;

/**
 * Exercise 31: Tạo constructor cho User.
 */
public class Exercise31UserConstructor {
    static class User {
        String name;
        int age;

        User(String name, int age) {
            // TODO
        }

        void showInfo() {
            System.out.println("Name: " + name + ", Age: " + age);
        }
    }

    public static void main(String[] args) {
        User user = new User("Charlie", 23);
        user.showInfo();
    }
}
