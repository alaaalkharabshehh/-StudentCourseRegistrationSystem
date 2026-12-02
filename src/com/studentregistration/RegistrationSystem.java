
package com.studentregistration;

import java.util.ArrayList;
import java.util.List;

public class RegistrationSystem {
    private List<Student> students = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();
    private List<Registration> registrations = new ArrayList<>();

    public boolean addStudent(Student student) {
        for (Student s : students) {
            if (s.getStudentId() == student.getStudentId()) {
                return false;
            }
        }
        students.add(student);
        return true;
    }

    public boolean addCourse(Course course) {
        for (Course c : courses) {
            if (c.getCourseId() == course.getCourseId()) {
                return false;
            }
        }
        courses.add(course);
        return true;
    }

    public List<Course> getAvailableCourses() {
        return courses;
    }

    public String registerStudent(int studentId, int courseId) {
        Student selectedStudent = null;
        Course selectedCourse = null;

        for (Student s : students) {
            if (s.getStudentId() == studentId) {
                selectedStudent = s;
                break;
            }
        }

        for (Course c : courses) {
            if (c.getCourseId() == courseId) {
                selectedCourse = c;
                break;
            }
        }

        if (selectedStudent == null) {
            return "Student does not exist.";
        }

        if (selectedCourse == null) {
            return "Course does not exist.";
        }

        for (Registration r : registrations) {
            if (r.getStudent().getStudentId() == studentId
                    && r.getCourse().getCourseId() == courseId) {
                return "Student is already registered in this course.";
            }
        }

        registrations.add(new Registration(selectedStudent, selectedCourse));
        return "Registration successful.";
    }

    public List<Course> getRegisteredCourses(int studentId) {
        List<Course> registeredCourses = new ArrayList<>();

        for (Registration r : registrations) {
            if (r.getStudent().getStudentId() == studentId) {
                registeredCourses.add(r.getCourse());
            }
        }

        return registeredCourses;
    }

    public boolean studentExists(int studentId) {
        for (Student s : students) {
            if (s.getStudentId() == studentId) {
                return true;
            }
        }
        return false;
    }
}
