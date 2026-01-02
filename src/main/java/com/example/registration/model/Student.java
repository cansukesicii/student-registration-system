package com.example.registration.model;

import java.util.ArrayList;
import java.util.List;

public class Student implements Registrable {

    private String studentId;
    private String name;
    private List<Course> courses;

    public Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
        this.courses = new ArrayList<>();
    }

    @Override
    public boolean registerCourse(Course course) {
        if (course == null) return false;

        // Prevent duplicate registration
        if (courses.contains(course)) {
            System.out.println("Already registered: " + course.getName());
            return false;
        }

        if (!course.enroll()) {
            System.out.println("Course is full: " + course.getName());
            return false;
        }

        courses.add(course);
        System.out.println(name + " registered to " + course.getName());
        return true;
    }

    @Override
    public boolean dropCourse(Course course) {
        if (course == null) return false;

        if (courses.remove(course)) {
            course.drop();
            System.out.println(name + " dropped " + course.getName());
            return true;
        }
        return false;
    }

    public double calculateTuition() {
        return courses.size() * 1000;
    }

    public List<Course> getRegisteredCourses() {
        return new ArrayList<>(courses);
    }

    protected int getRegisteredCourseCount() {
        return courses.size();
    }

    public String getName() { return name; }
    public String getStudentId() { return studentId; }
}
