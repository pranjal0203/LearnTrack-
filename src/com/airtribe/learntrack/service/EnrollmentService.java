package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentService {
    private ArrayList<Enrollment> enrollments = new ArrayList<>();

    public void enrollStudent(int studentId, int courseId) {
        Enrollment e = new Enrollment(
                IdGenerator.getNextEnrollmentId(),
                studentId,
                courseId,
                LocalDate.now()
        );
        enrollments.add(e);
        System.out.println("✅ Student enrolled successfully!");
    }

    public void listEnrollments() {
        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found.");
            return;
        }
        for (Enrollment e : enrollments) {
            System.out.println(
                "Enrollment ID: " + e + " | StudentID: " + e.getStudentId() +
                " | CourseID: " + e.getCourseId() + " | Status: " + e.getStatus()
            );
        }
    }

    public void listEnrollmentsByStudent(int studentId) {
        List<Enrollment> found = new ArrayList<>();
        for (Enrollment e : enrollments) {
            if (e.getStudentId() == studentId) {
                found.add(e);
            }
        }

        if (found.isEmpty()) {
            System.out.println("No enrollments found for this student.");
            return;
        }

        for (Enrollment e : found) {
            System.out.println("Course ID: " + e.getCourseId() + " | Status: " + e.getStatus());
        }
    }

    public void markCompleted(int enrollmentId) throws EntityNotFoundException {
        Enrollment e = findById(enrollmentId);
        e.markCompleted();
        System.out.println("Enrollment marked as COMPLETED.");
    }

    private Enrollment findById(int id) throws EntityNotFoundException {
        for (Enrollment e : enrollments) {
            if (e.getStudentId() == id) return e;
        }
        throw new EntityNotFoundException("Enrollment not found with ID: " + id);
    }
}
