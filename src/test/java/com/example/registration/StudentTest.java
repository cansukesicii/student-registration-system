package com.example.registration;

import com.example.registration.model.Course;
import com.example.registration.model.GraduateStudent;
import com.example.registration.model.Student;
import com.example.registration.service.CourseCatalog;
import com.example.registration.service.RegistrationService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StudentTest {

    @Test
    void duplicateRegistrationIsPreventedByCourseCode() {
        Student s = new Student("S001", "Cansu");
        Course c1 = new Course("CS101", "Programming", 10);
        Course c2 = new Course("CS101", "Programming duplicate object", 10);

        assertTrue(s.registerCourse(c1));
        assertFalse(s.registerCourse(c2));
        assertEquals(1, s.getRegisteredCourses().size());
    }

    @Test
    void capacityIsEnforced() {
        Student s1 = new Student("S001", "Cansu");
        Student s2 = new Student("S002", "Ayse");
        Course c = new Course("CS101", "Programming", 1);

        assertTrue(s1.registerCourse(c));
        assertFalse(s2.registerCourse(c));
        assertEquals(1, c.getEnrolled());
    }

    @Test
    void dropFreesUpCapacity() {
        Student s1 = new Student("S001", "Cansu");
        Student s2 = new Student("S002", "Ayse");
        Course c = new Course("CS101", "Programming", 1);

        assertTrue(s1.registerCourse(c));
        assertTrue(s1.dropCourse(c));
        assertTrue(s2.registerCourse(c));
        assertEquals(1, c.getEnrolled());
    }

    @Test
    void graduateTuitionOverridesStudentTuition() {
        Course c1 = new Course("CS101", "Programming", 10);
        Course c2 = new Course("CS102", "Data Structures", 10);

        Student s = new Student("S001", "Cansu");
        GraduateStudent g = new GraduateStudent("G001", "Ahmet");

        assertTrue(s.registerCourse(c1));
        assertTrue(s.registerCourse(c2));
        assertTrue(g.registerCourse(c1));
        assertTrue(g.registerCourse(c2));

        assertEquals(2000.0, s.calculateTuition());
        assertEquals(3000.0, g.calculateTuition());
    }

    @Test
    void registrationServiceChecksCatalogPresence() {
        CourseCatalog catalog = new CourseCatalog();
        catalog.addCourse(new Course("CS101", "Programming", 10));

        RegistrationService service = new RegistrationService(catalog);
        Student s = new Student("S001", "Cansu");

        assertTrue(service.register(s, "CS101"));
        assertFalse(service.register(s, "NOPE"));
        assertEquals(1, service.getRegistrations().size());
    }
}
