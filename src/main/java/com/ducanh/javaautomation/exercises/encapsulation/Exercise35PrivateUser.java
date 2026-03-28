package com.ducanh.javaautomation.exercises.encapsulation;

/**
 * Exercise 35: Dùng private và getter/setter.
 */
public class Exercise35PrivateUser {
    static class User {
        private String name;

        public String getName() {
            return "";
        }

        public void setName(String name) {
            // TODO
        }
    }

    public static void main(String[] args) {
        User user = new User();
        user.setName("Duc Anh");
        System.out.println(user.getName());
    }
}
