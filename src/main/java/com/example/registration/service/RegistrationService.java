package com.example.registration.service;

import com.example.registration.model.Course;
import com.example.registration.model.Registration;
import com.example.registration.model.Student;

import java.util.ArrayList;
import java.util.List;

public class RegistrationService {

    private final CourseCatalog catalog;
    private final List<Registration> registrations = new ArrayList<>();

    public RegistrationService(CourseCatalog catalog) {
        this.catalog = catalog;
    }

    public boolean register(Student student, String courseCode) {
        if (student == null || courseCode == null) return false;

        Course course = catalog.findByCode(courseCode);
        if (course == null) {
            System.out.println("Course not found in catalog: " + courseCode);
            return false;
        }

        boolean ok = student.registerCourse(course);
        if (ok) registrations.add(new Registration(student, course));
        return ok;
    }

    public boolean drop(Student student, String courseCode) {
        if (student == null || courseCode == null) return false;

        Course course = catalog.findByCode(courseCode);
        if (course == null) return false;

        boolean ok = student.dropCourse(course);
        if (ok) registrations.removeIf(r ->
                r.getStudent().equals(student) && r.getCourse().equals(course)
        );
        return ok;
    }

    public List<Registration> getRegistrations() {
        return new ArrayList<>(registrations);
    }
}
