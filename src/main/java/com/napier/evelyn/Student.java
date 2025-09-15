package com.napier.evelyn;

public class Student {
    String name;
    int age;
    String grade;

    public static void main(String[] args) {
        // Create a student object
        Student s1 = new Student();
        s1.name = "Alice";
        s1.age = 20;
        s1.grade = "A";

        // Print student information
        System.out.println("Student Name: " + s1.name);
        System.out.println("Student Age: " + s1.age);
        System.out.println("Student Grade: " + s1.grade);
    }
}
