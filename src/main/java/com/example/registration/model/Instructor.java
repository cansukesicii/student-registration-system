package com.example.registration.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Instructor {

    private final String id;
    private final String name;
    private final List<Course> coursesTaught = new ArrayList<>();

    public Instructor(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() { return id; }
    public String getName() { return name; }

    public List<Course> getCoursesTaught() {
        return new ArrayList<>(coursesTaught);
    }

    public void assignToCourse(Course course) {
        if (course == null) return;
        course.setInstructor(this);
        if (!coursesTaught.contains(course)) {
            coursesTaught.add(course);
        }
    }
}
