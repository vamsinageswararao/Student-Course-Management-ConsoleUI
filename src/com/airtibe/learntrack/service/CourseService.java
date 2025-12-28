package com.airtibe.learntrack.service;

import com.airtibe.learntrack.entity.Course;
import com.airtibe.learntrack.exception.EntityNotFoundException;
import com.airtibe.learntrack.repository.CourseRepository;

import java.util.List;
import static com.airtibe.learntrack.util.InputValidator.getIntInput;

public class CourseService {
    private final CourseRepository repository;

    public CourseService() {
        this.repository = new CourseRepository();
    }

    public void addCourse(Course course) {
        repository.save(course);
    }

    public void listCourses() {
        List<Course> courses = repository.findAll();
        if(courses.isEmpty()){
            System.out.println("No courses available");
            return;
        }
        courses.forEach(
                c -> System.out.println(c.toString())
        );
    }

    public Course getCourseById(int id) throws EntityNotFoundException {
        Course course = repository.findById(id);
        if (course == null) {
            throw new EntityNotFoundException("Course with ID " + id + " not found");
        }
        return course;
    }

    public void deactivateCourse(){
        System.out.println("\n--- Deactivate Course ---");
        int id = getIntInput("Enter Course ID to deactivate: ");

        Course course = repository.findById(id);
        if (course != null) {
            if (!course.isActive()) {
                System.out.println("Course is already inactive.");
            } else {
                course.setActive(false);
                System.out.println("Course deactivated successfully!");
            }
        } else {
            System.out.println("Course not found.");
        }
    }

    public void activateCourse(){
        System.out.println("\n--- Activate Course ---");
        int id = getIntInput("Enter course ID to activate: ");

        Course course = repository.findById(id);
        if (course != null) {
            if (course.isActive()) {
                System.out.println("Course is already active.");
            } else {
                course.setActive(true);
                System.out.println("Course activated successfully!");
            }
        } else {
            System.out.println("Course not found.");
        }
    }
}
