package com.ducanh.javaautomation.solutions.oop;

/**
 * Solution 31: Tạo constructor cho User.
 */
public class Solution31UserConstructor {
    static class User {
        String name;
        int age;

        User(String name, int age) {
            this.name = name;
            this.age = age;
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
