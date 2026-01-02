package com.example.registration.app;

import com.example.registration.model.Course;
import com.example.registration.model.GraduateStudent;
import com.example.registration.model.Instructor;
import com.example.registration.model.Student;
import com.example.registration.service.CourseCatalog;
import com.example.registration.service.RegistrationService;

public class Main {

    public static void main(String[] args) {

        // ---------- COURSES ----------
        Course c1 = new Course("CS101", "Programming", 1);
        Course c2 = new Course("CS102", "Data Structures", 25);

        // ---------- CATALOG ----------
        CourseCatalog catalog = new CourseCatalog();
        catalog.addCourse(c1);
        catalog.addCourse(c2);

        // ---------- ADD / REMOVE COURSE DEMO ----------
        System.out.println("\n--- Add / Remove Course DEMO ---");

        Course c3 = new Course("CS103", "Algorithms", 40);
        catalog.addCourse(c3);

        System.out.println("After ADD (CS103):");
        for (Course c : catalog.getCourses()) {
            System.out.println("- " + c.getCode() + " " + c.getName());
        }

        boolean removed = catalog.removeCourseByCode("CS102");
        System.out.println("\nRemoved CS102? " + removed);

        System.out.println("After REMOVE (CS102):");
        for (Course c : catalog.getCourses()) {
            System.out.println("- " + c.getCode() + " " + c.getName());
        }

        // CS102'yi geri ekleyelim (ileride kullanacağız)
        catalog.addCourse(c2);

        // ---------- INSTRUCTOR ----------
        Instructor instructor = new Instructor("I001", "Dr. Smith");
        instructor.assignToCourse(c1);

        // ---------- STUDENTS ----------
        Student s1 = new Student("S001", "Cansu");
        GraduateStudent g1 = new GraduateStudent("G001", "Ahmet");

        // ---------- REGISTRATION SERVICE ----------
        RegistrationService service = new RegistrationService(catalog);

        System.out.println("\n--- Registration DEMO ---");

// Student registrations
        service.register(s1, "CS101");   // success
        service.register(s1, "CS102");   // success

// Graduate student registration (polymorphism proof)
        service.register(g1, "CS103");   // grad success -> tuition > 0

// Failure scenarios
        service.register(s1, "CS101");   // duplicate -> fail
        service.register(g1, "CS101");   // capacity full -> fail
        service.register(s1, "NOPE");    // not in catalog -> fail

        // ---------- TUITION ----------
        System.out.println("\n--- Tuition ---");
        System.out.println("Student tuition: " + s1.calculateTuition());
        System.out.println("Graduate tuition: " + g1.calculateTuition());

        // ---------- FINAL CATALOG LIST ----------
        System.out.println("\nCatalog courses:");
        for (Course c : catalog.getCourses()) {
            System.out.println(
                    "- " + c.getCode() + " " + c.getName()
                            + " (" + c.getEnrolled() + "/" + c.getCapacity() + ")"
                            + (c.getInstructor() != null
                            ? " | Instructor: " + c.getInstructor().getName()
                            : "")
            );
        }

        // ---------- ALL REGISTRATIONS ----------
        System.out.println("\nAll registrations:");
        service.getRegistrations().forEach(System.out::println);
    }
}
