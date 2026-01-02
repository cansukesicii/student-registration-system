package com.example.registration.model;

public class GraduateStudent extends Student {

    public GraduateStudent(String studentId, String name) {
        super(studentId, name);
    }

    @Override
    public double calculateTuition() {
        return getRegisteredCourseCount() * 1500;
    }
}
