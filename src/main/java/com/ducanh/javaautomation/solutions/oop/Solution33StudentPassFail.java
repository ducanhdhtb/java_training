package com.ducanh.javaautomation.solutions.oop;

/**
 * Solution 33: Tạo class Student và kiểm tra pass/fail.
 */
public class Solution33StudentPassFail {
    static class Student {
        String name;
        double score;

        Student(String name, double score) {
            this.name = name;
            this.score = score;
        }

        boolean isPassed() {
            return score >= 5;
        }
    }

    public static void main(String[] args) {
        Student student = new Student("Duc Anh", 7.5);
        System.out.println("Pass? " + student.isPassed());
    }
}
