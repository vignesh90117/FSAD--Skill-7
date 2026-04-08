package com.example.skill7;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    private final List<Course> courses = new ArrayList<>();

    // Add a course
    public Course addCourse(Course course) {
        courses.add(course);
        return course;
    }

    // Get all courses
    public List<Course> getAllCourses() {
        return courses;
    }

    // Get course by ID
    public Optional<Course> getCourseById(int id) {
        return courses.stream().filter(c -> c.getCourseId() == id).findFirst();
    }

    // Update course
    public Optional<Course> updateCourse(int id, Course updatedCourse) {
        Optional<Course> existingCourse = getCourseById(id);
        existingCourse.ifPresent(course -> {
            course.setTitle(updatedCourse.getTitle());
            course.setDuration(updatedCourse.getDuration());
            course.setFee(updatedCourse.getFee());
        });
        return existingCourse;
    }

    // Delete course
    public boolean deleteCourse(int id) {
        return courses.removeIf(c -> c.getCourseId() == id);
    }

    // Search by title
    public List<Course> searchByTitle(String title) {
        List<Course> result = new ArrayList<>();
        for (Course c : courses) {
            if (c.getTitle().toLowerCase().contains(title.toLowerCase())) {
                result.add(c);
            }
        }
        return result;
    }
}