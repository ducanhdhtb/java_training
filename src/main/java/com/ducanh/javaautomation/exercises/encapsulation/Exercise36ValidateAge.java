package com.ducanh.javaautomation.exercises.encapsulation;

/**
 * Exercise 36: Validate age trong setter.
 */
public class Exercise36ValidateAge {
    static class User {
        private int age;

        public int getAge() {
            return age;
        }

        public void setAge(int age) {
            // TODO: chỉ cho age > 0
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
