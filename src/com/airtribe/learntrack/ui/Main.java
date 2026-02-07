package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService = new EnrollmentService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== LearnTrack Main Menu =====");
            System.out.println("1. Manage Students");
            System.out.println("2. Manage Courses");
            System.out.println("3. Manage Enrollments");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            int mainChoice;
            try {
                mainChoice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("⚠️ Please enter a valid number!");
                continue;
            }

            switch (mainChoice) {
                case 1 -> handleStudentMenu(sc, studentService);
                case 2 -> handleCourseMenu(sc, courseService);
                case 3 -> handleEnrollmentMenu(sc, enrollmentService, studentService, courseService);
                case 0 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("⚠️ Invalid choice. Try again.");
            }
        }
    }

    private static void handleStudentMenu(Scanner sc, StudentService studentService) {
        System.out.println("\n--- Student Management ---");
        System.out.println("1. Add Student");
        System.out.println("2. List Students");
        System.out.println("3. Search Student by ID");
        System.out.print("Option: ");

        int sub = Integer.parseInt(sc.nextLine());

        switch (sub) {
            case 1 -> {
                System.out.print("First name: ");
                String fn = sc.nextLine();
                System.out.print("Last name: ");
                String ln = sc.nextLine();
                System.out.print("Email: ");
                String email = sc.nextLine();
                System.out.print("Batch: ");
                String batch = sc.nextLine();

                Student s = new Student(IdGenerator.getNextStudentId(), fn, ln, email, batch);
                studentService.addStudent(s);
                System.out.println("✅ Student added successfully!");
            }
            case 2 -> studentService.listStudents();
            case 3 -> {
                System.out.print("Enter Student ID: ");
                int sid = Integer.parseInt(sc.nextLine());
                try {
                    Student found = studentService.findById(sid);
                    System.out.println("✅ Found Student: " + found.getDisplayName() + " (Batch: " + found.getBatch() + ")");
                } catch (EntityNotFoundException e) {
                    System.out.println("❌ " + e.getMessage());
                }
            }
            default -> System.out.println("⚠️ Invalid option. Try again.");
        }
    }

    private static void handleCourseMenu(Scanner sc, CourseService courseService) {
        System.out.println("\n--- Course Management ---");
        System.out.println("1. Add Course");
        System.out.println("2. List Courses");
        System.out.println("3. Deactivate Course");
        System.out.print("Option: ");

        int sub = Integer.parseInt(sc.nextLine());

        switch (sub) {
            case 1 -> {
                System.out.print("Course name: ");
                String cn = sc.nextLine();
                System.out.print("Description: ");
                String desc = sc.nextLine();
                System.out.print("Duration (weeks): ");
                int dur = Integer.parseInt(sc.nextLine());

                Course c = new Course(IdGenerator.getNextCourseId(), cn, desc, dur);
                courseService.addCourse(c);
                System.out.println("✅ Course added successfully!");
            }
            case 2 -> courseService.listCourses();
            case 3 -> {
                System.out.print("Enter Course ID to deactivate: ");
                int cid = Integer.parseInt(sc.nextLine());
                try {
                    courseService.deactivateCourse(cid);
                } catch (EntityNotFoundException e) {
                    System.out.println("❌ " + e.getMessage());
                }
            }
            default -> System.out.println("⚠️ Invalid option. Try again.");
        }
    }

    private static void handleEnrollmentMenu(Scanner sc, EnrollmentService enrollmentService,
                                             StudentService studentService, CourseService courseService) {
        System.out.println("\n--- Enrollment Management ---");
        System.out.println("1. Enroll Student");
        System.out.println("2. List All Enrollments");
        System.out.println("3. View Enrollments by Student");
        System.out.print("Option: ");

        int sub = Integer.parseInt(sc.nextLine());

        switch (sub) {
            case 1 -> {
                System.out.print("Enter Student ID: ");
                int sid = Integer.parseInt(sc.nextLine());
                System.out.print("Enter Course ID: ");
                int cid = Integer.parseInt(sc.nextLine());

                // Optional: check if IDs exist before enrolling
                try {
                    studentService.findById(sid);
                    courseService.findById(cid);
                    enrollmentService.enrollStudent(sid, cid);
                } catch (EntityNotFoundException e) {
                    System.out.println("❌ Cannot enroll: " + e.getMessage());
                }
            }

            case 2 -> enrollmentService.listEnrollments();

            case 3 -> {
                System.out.print("Enter Student ID: ");
                int sid = Integer.parseInt(sc.nextLine());
                enrollmentService.listEnrollmentsByStudent(sid);
            }

            default -> System.out.println("⚠️ Invalid option. Try again.");
        }
    }
}
