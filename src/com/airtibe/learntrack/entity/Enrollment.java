package com.airtibe.learntrack.entity;

import com.airtibe.learntrack.enums.EnrollmentStatus;
import com.airtibe.learntrack.util.IdGenerator;

import java.time.LocalDate;

public class Enrollment {
    private final int id;
    private final int studentId;
    private final int courseId;
    private final LocalDate enrollmentDate;
    private EnrollmentStatus status;

    public Enrollment(int studentId, int courseId) {
        this.id = IdGenerator.getNextEnrollmentId();
        this.studentId = studentId;
        this.courseId = courseId;
        this.enrollmentDate = LocalDate.now();
        this.status = EnrollmentStatus.ACTIVE;
    }

    public int getId() { return id; }
    public int getStudentId() { return studentId; }
    public int getCourseId() { return courseId;}
    public LocalDate getEnrollmentDate() { return enrollmentDate; }
    public EnrollmentStatus getStatus() { return status; }
    public void setStatus(EnrollmentStatus status) { this.status = status; }

    @Override
    public String toString() {
        return "Enrollment{" +
                "id=" + id +
                ", studentId=" + studentId +
                ", courseId=" + courseId +
                ", enrollmentDate=" + enrollmentDate +
                ", status=" + status +
                '}';
    }
}
