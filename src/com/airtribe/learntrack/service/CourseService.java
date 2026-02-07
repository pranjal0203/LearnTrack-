package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;

import java.util.ArrayList;

public class CourseService {
    private ArrayList<Course> courses = new ArrayList<>();

    public void addCourse(Course c) {
        courses.add(c);
    }

    public void listCourses() {
        if (courses.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }
        for (Course c : courses) {
            System.out.println(
                    c.getId() + " | " + c.getCourseName() +
                            " (" + (c.isActive() ? "Active" : "Inactive") + ")"
            );
        }
    }

    public Course findById(int id) throws EntityNotFoundException {
        for (Course c : courses) {
            if (c.getId() == id) return c;
        }
        throw new EntityNotFoundException("Course not found with ID: " + id);
    }

    public void deactivateCourse(int id) throws EntityNotFoundException {
        Course c = findById(id);
        c.deactivate();
        System.out.println("✅ Course deactivated successfully.");
    }
}
