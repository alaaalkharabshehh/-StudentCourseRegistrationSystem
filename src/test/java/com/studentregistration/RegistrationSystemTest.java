
package com.studentregistration;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegistrationSystemTest {

    @Test
    void testAddStudent() {
        RegistrationSystem system = new RegistrationSystem();

        boolean result = system.addStudent(new Student(101, "Alaa"));

        assertTrue(result);
    }

    @Test
    void testDuplicateStudent() {
        RegistrationSystem system = new RegistrationSystem();

        system.addStudent(new Student(101, "Alaa"));

        boolean result = system.addStudent(new Student(101, "Ahmad"));

        assertFalse(result);
    }

    @Test
    void testAddCourse() {
        RegistrationSystem system = new RegistrationSystem();

        boolean result = system.addCourse(new Course(10, "Java"));

        assertTrue(result);
    }

    @Test
    void testSuccessfulRegistration() {
        RegistrationSystem system = new RegistrationSystem();

        system.addStudent(new Student(101, "Alaa"));
        system.addCourse(new Course(10, "Java"));

        String result = system.registerStudent(101, 10);

        assertEquals("Registration successful.", result);
    }

    @Test
    void testDuplicateRegistration() {
        RegistrationSystem system = new RegistrationSystem();

        system.addStudent(new Student(101, "Alaa"));
        system.addCourse(new Course(10, "Java"));
        system.registerStudent(101, 10);

        String result = system.registerStudent(101, 10);

        assertEquals("Student is already registered in this course.", result);
    }

    @Test
    void testStudentDoesNotExist() {
        RegistrationSystem system = new RegistrationSystem();

        system.addCourse(new Course(10, "Java"));

        String result = system.registerStudent(999, 10);

        assertEquals("Student does not exist.", result);
    }

    @Test
    void testCourseDoesNotExist() {
        RegistrationSystem system = new RegistrationSystem();

        system.addStudent(new Student(101, "Alaa"));

        String result = system.registerStudent(101, 999);

        assertEquals("Course does not exist.", result);
    }
}
