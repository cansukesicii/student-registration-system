package com.example.registration.service;

import com.example.registration.model.Course;

import java.util.ArrayList;
import java.util.List;

public class CourseCatalog {

    private final List<Course> courses = new ArrayList<>();

    // ADD (duplicate engeller: Course.equals => code olmalı)
    public void addCourse(Course course) {
        if (course == null) return;
        if (!courses.contains(course)) {
            courses.add(course);
        }
    }

    // REMOVE (minimum feature)
    public boolean removeCourse(Course course) {
        if (course == null) return false;
        return courses.remove(course);
    }

    // REMOVE by code (hocaya demo için çok kullanışlı)
    public boolean removeCourseByCode(String code) {
        Course c = findByCode(code);
        if (c == null) return false;
        return courses.remove(c);
    }

    // FIND (RegistrationService bunu kullanıyor)
    public Course findByCode(String code) {
        if (code == null) return null;
        for (Course c : courses) {
            if (code.equals(c.getCode())) return c;
        }
        return null;
    }

    // VIEW LIST (dışarıya güvenli kopya döndür)
    public List<Course> getCourses() {
        return new ArrayList<>(courses);
    }
}
