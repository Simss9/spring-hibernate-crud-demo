package com.example;

public class Student {
    private Course course;

    public Student(Course course) {
        this.course = course;
    }

    public void display() {
        System.out.println("Student object created via Spring Dependency Injection.");
        course.showCourse();
    }
}

