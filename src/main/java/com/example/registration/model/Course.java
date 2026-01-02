package com.example.registration.model;

import java.util.Objects;

public class Course {
    private final String code;
    private final String name;
    private final int capacity;
    private int enrolled;
    private Instructor instructor;

    public Course(String code, String name, int capacity) {
        this.code = code;
        this.name = name;
        this.capacity = capacity;
        this.enrolled = 0;
    }

    public String getCode() { return code; }
    public String getName() { return name; }
    public int getCapacity() { return capacity; }
    public int getEnrolled() { return enrolled; }

    public Instructor getInstructor() { return instructor; }
    public void setInstructor(Instructor instructor) { this.instructor = instructor; }

    /** Attempts to enroll one student. Returns false if full. */
    public boolean enroll() {
        if (enrolled >= capacity) return false;
        enrolled++;
        return true;
    }

    /** Drops one student (if possible). */
    public void drop() {
        if (enrolled > 0) enrolled--;
    }

}
