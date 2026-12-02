
package com.studentregistration;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        RegistrationSystem system = new RegistrationSystem();

        int choice = 0;

        while (choice != 6) {
            System.out.println("\n===== Student Course Registration System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Add Course");
            System.out.println("3. Display Available Courses");
            System.out.println("4. Register Student in Course");
            System.out.println("5. Display Student's Registered Courses");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Student ID: ");
                    int studentId = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = input.nextLine();

                    if (system.addStudent(new Student(studentId, name))) {
                        System.out.println("Student added successfully.");
                    } else {
                        System.out.println("Student ID already exists.");
                    }
                    break;

                case 2:
                    System.out.print("Enter Course ID: ");
                    int courseId = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter Course Name: ");
                    String courseName = input.nextLine();

                    if (system.addCourse(new Course(courseId, courseName))) {
                        System.out.println("Course added successfully.");
                    } else {
                        System.out.println("Course ID already exists.");
                    }
                    break;

                case 3:
                    for (Course course : system.getAvailableCourses()) {
                        System.out.println(course);
                    }
                    break;

                case 4:
                    System.out.print("Enter Student ID: ");
                    int sId = input.nextInt();

                    System.out.print("Enter Course ID: ");
                    int cId = input.nextInt();

                    System.out.println(system.registerStudent(sId, cId));
                    break;

                case 5:
                    System.out.print("Enter Student ID: ");
                    int searchId = input.nextInt();

                    if (system.studentExists(searchId)) {
                        for (Course course : system.getRegisteredCourses(searchId)) {
                            System.out.println(course);
                        }
                    } else {
                        System.out.println("Student does not exist.");
                    }
                    break;

                case 6:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }

        input.close();
    }
}
