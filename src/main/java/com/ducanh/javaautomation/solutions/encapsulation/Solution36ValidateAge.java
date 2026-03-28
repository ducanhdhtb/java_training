package com.ducanh.javaautomation.solutions.encapsulation;

/**
 * Solution 36: Validate age trong setter.
 */
public class Solution36ValidateAge {
    static class User {
        private int age;

        public int getAge() {
            return age;
        }

        public void setAge(int age) {
            if (age > 0) {
                this.age = age;
            } else {
                System.out.println("Age must be > 0");
            }
        }
    }

    public static void main(String[] args) {
        User user = new User();
        user.setAge(25);
        System.out.println("Age = " + user.getAge());
        user.setAge(-5);
        System.out.println("Age after invalid input = " + user.getAge());
    }
}
