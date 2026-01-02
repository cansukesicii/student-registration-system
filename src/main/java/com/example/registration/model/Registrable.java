package com.example.registration.model;

public interface Registrable {
    /**
     * Tries to register the student to the given course.
     * @return true if registration succeeds; false otherwise.
     */
    boolean registerCourse(Course course);

    /**
     * Tries to drop the given course.
     * @return true if the course was dropped; false otherwise.
     */
    boolean dropCourse(Course course);
}
