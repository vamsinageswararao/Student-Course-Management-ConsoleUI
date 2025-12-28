package com.airtibe.learntrack.service;

import com.airtibe.learntrack.entity.Course;
import com.airtibe.learntrack.entity.Enrollment;
import com.airtibe.learntrack.entity.Student;
import com.airtibe.learntrack.enums.EnrollmentStatus;
import com.airtibe.learntrack.exception.EntityNotFoundException;
import com.airtibe.learntrack.repository.EnrollmentRepository;

import java.util.List;

public class EnrollmentService {
    private EnrollmentRepository repository;
    private StudentService studentService;
    private CourseService courseService;

    public EnrollmentService(StudentService studentService,CourseService courseService) {
        this.repository = new EnrollmentRepository();
        this.studentService = studentService;
        this.courseService = courseService;
    }

    public Enrollment enrollStudent(int studentId, int courseId) throws EntityNotFoundException, IllegalStateException {
        try {
            Student student = studentService.findStudentById(studentId);

            if (!student.isActive()) {
                throw new IllegalStateException("Cannot enroll inactive student");
            }
        } catch (EntityNotFoundException e) {
            throw new EntityNotFoundException("Student with ID " + studentId + " not found");
        }

        try {
            Course course = courseService.getCourseById(courseId);

            if (!course.isActive()) {
                throw new IllegalStateException("Cannot enroll in inactive course");
            }
        } catch (EntityNotFoundException e) {
            throw new EntityNotFoundException("Course with ID " + courseId + " not found");
        }

        List<Enrollment> existingEnrollments = repository.findByStudentId(studentId);
        for (Enrollment enrollment : existingEnrollments) {
            if (enrollment.getCourseId() == courseId && enrollment.getStatus() == EnrollmentStatus.ACTIVE) {
                throw new IllegalStateException("Student is already enrolled in this course with ACTIVE status");
            }
        }

        Enrollment enrollment = new Enrollment(studentId, courseId);
        return repository.save(enrollment);
    }

    public void getAllEnrollments() {
        List<Enrollment> enrollments = repository.findAll();
        if(enrollments.isEmpty()){
            System.out.println("No enrollments found");
            return;
        }
        enrollments.forEach(
                e -> System.out.println(e.toString())
        );
    }

    public List<Enrollment> getEnrollmentsByStudent(int studentId) throws EntityNotFoundException {
        if (studentId <= 0) {
            throw new EntityNotFoundException("Invalid student ID");
        }
        return repository.findByStudentId(studentId);
    }

    public boolean markEnrollmentCompleted(int enrollmentId) throws EntityNotFoundException {
        Enrollment enrollment = repository.findById(enrollmentId);
        if (enrollment == null) {
            throw new EntityNotFoundException("Enrollment with ID " + enrollmentId + " not found");
        }

        if (enrollment.getStatus() == EnrollmentStatus.COMPLETED) {
            return false;
        }

        enrollment.setStatus(EnrollmentStatus.COMPLETED);
        return repository.update(enrollment);
    }

    public boolean markEnrollmentCancelled(int enrollmentId) throws EntityNotFoundException {
        Enrollment enrollment = repository.findById(enrollmentId);
        if (enrollment == null) {
            throw new EntityNotFoundException("Enrollment with ID " + enrollmentId + " not found");
        }

        if (enrollment.getStatus() == EnrollmentStatus.CANCELLED) {
            return false;
        }

        enrollment.setStatus(EnrollmentStatus.CANCELLED);
        return repository.update(enrollment);
    }
}
