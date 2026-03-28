package com.ducanh.javaautomation.solutions.encapsulation;

/**
 * Solution 35: Dùng private và getter/setter.
 */
public class Solution35PrivateUser {
    static class User {
        private String name;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }

    public static void main(String[] args) {
        User user = new User();
        user.setName("Duc Anh");
        System.out.println(user.getName());
    }
}
