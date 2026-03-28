package com.ducanh.javaautomation.exercises.oop;

/**
 * Exercise 33: Tạo class Student và kiểm tra pass/fail.
 */
public class Exercise33StudentPassFail {
    static class Student {
        String name;
        double score;

        Student(String name, double score) {
            this.name = name;
            this.score = score;
        }

        boolean isPassed() {
            // TODO: pass nếu score >= 5
            return false;
        }
    }

    public static void main(String[] args) {
        Student student = new Student("Duc Anh", 7.5);
        System.out.println("Pass? " + student.isPassed());
    }
}
