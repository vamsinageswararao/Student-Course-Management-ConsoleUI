package com.airtibe.learntrack;

import com.airtibe.learntrack.entity.Course;
import com.airtibe.learntrack.entity.Enrollment;
import com.airtibe.learntrack.entity.Student;
import com.airtibe.learntrack.exception.EntityNotFoundException;
import com.airtibe.learntrack.service.CourseService;
import com.airtibe.learntrack.service.EnrollmentService;
import com.airtibe.learntrack.service.StudentService;

import java.util.List;
import java.util.Scanner;

import static com.airtibe.learntrack.util.InputValidator.closeInput;
import static com.airtibe.learntrack.util.InputValidator.getIntInput;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentService studentService = new StudentService();
    private static final CourseService courseService = new CourseService();
    private static final EnrollmentService enrollmentService = new EnrollmentService(studentService,courseService);

    public static void main(String[] args) {
        boolean running = true;
        try{
            while (running) {
                displayMainMenu();
                int choice = getIntInput("Enter your choice: ");

                switch (choice) {
                    case 1:
                        studentManagementMenu();
                        break;
                    case 2:
                        courseManagementMenu();
                        break;
                    case 3:
                        enrollmentManagementMenu();
                        break;
                    case 4:
                        running = false;
                        System.out.println("\nThank you for using Course Management System. Goodbye!");
                        break;
                    default:
                        System.out.println("\nInvalid choice. Please try again.");
                }
            }
            closeInput();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

    }

    // ==================== MAIN MENU ====================
    private static void displayMainMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("     COURSE MANAGEMENT SYSTEM");
        System.out.println("=".repeat(50));
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("4. Exit");
        System.out.println("=".repeat(50));
    }

    // ==================== STUDENT MANAGEMENT ====================
    private static void studentManagementMenu() {
        boolean back = false;

        while (!back) {
            System.out.println("\n" + "-".repeat(50));
            System.out.println("     STUDENT MANAGEMENT");
            System.out.println("-".repeat(50));
            System.out.println("1. Add Student");
            System.out.println("2. Get All Students");
            System.out.println("3. Deactivate Student");
            System.out.println("4. Activate Student");
            System.out.println("5. Search Student by ID");
            System.out.println("6. Back to Main Menu");
            System.out.println("-".repeat(50));

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    studentService.listStudents();
                    break;
                case 3:
                    studentService.deactivateStudent();
                    break;
                case 4:
                    studentService.activateStudent();
                    break;
                case 5:
                    studentService.getStudentById();
                    break;
                case 6:
                    back = true;
                    break;
                default:
                    System.out.println("\n Invalid choice. Please try again.");
            }
        }
    }

    private static void addStudent() {
        try{
            System.out.println("\n--- Add New Student ---");

            System.out.print("Enter student first name: ");
            String firstName = scanner.nextLine();

            System.out.print("Enter student last name: ");
            String lastName = scanner.nextLine();

            System.out.print("Enter student email: ");
            String email = scanner.nextLine();

            System.out.print("Enter student Batch: ");
            String batch = scanner.nextLine();

            Student student = new Student( firstName, lastName, email, batch);
            studentService.addStudent(student);

            System.out.println("\n Student added successfully!");
            System.out.println(student);
        }catch (Exception e){
            System.out.println("Error adding student: " + e);
        }
    }

    // ==================== COURSE MANAGEMENT ====================
    private static void courseManagementMenu() {
        boolean back = false;

        while (!back) {
            System.out.println("\n" + "-".repeat(50));
            System.out.println("     COURSE MANAGEMENT");
            System.out.println("-".repeat(50));
            System.out.println("1. Add Course");
            System.out.println("2. Get All Courses");
            System.out.println("3. Deactivate Course");
            System.out.println("4. Activate Course");
            System.out.println("5. Back to Main Menu");
            System.out.println("-".repeat(50));

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    addCourse();
                    break;
                case 2:
                    courseService.listCourses();
                    break;
                case 3:
                    courseService.deactivateCourse();
                    break;
                case 4:
                    courseService.activateCourse();
                    break;
                case 5:
                    back = true;
                    break;
                default:
                    System.out.println("\nInvalid choice. Please try again.");
            }
        }
    }

    private static void addCourse() {
        System.out.println("\n--- Add New Course ---");

        System.out.print("Enter course name: ");
        String name = scanner.nextLine();

        System.out.print("Enter course description: ");
        String description = scanner.nextLine();

        System.out.print("Enter course duration in weeks: ");
        int credits = scanner.nextInt();

        Course course = new Course(name, description, credits);
        courseService.addCourse(course);

        System.out.println("\nCourse added successfully!");
        System.out.println(course);
    }

    // ==================== ENROLLMENT MANAGEMENT MENU ====================
    private static void enrollmentManagementMenu() {
        boolean back = false;

        while (!back) {
            System.out.println("\n" + "-".repeat(50));
            System.out.println("     ENROLLMENT MANAGEMENT");
            System.out.println("-".repeat(50));
            System.out.println("1. Enroll Student in Course");
            System.out.println("2. Get All Enrollments");
            System.out.println("3. View Enrollments by Student");
            System.out.println("4. Mark Enrollment as Completed");
            System.out.println("5. Mark Enrollment as Cancelled");
            System.out.println("6. Back to Main Menu");
            System.out.println("-".repeat(50));

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    enrollStudent();
                    break;
                case 2:
                    enrollmentService.getAllEnrollments();
                    break;
                case 3:
                    viewEnrollmentsByStudent();
                    break;
                case 4:
                    markEnrollmentCompleted();
                    break;
                case 5:
                    markEnrollmentCancelled();
                    break;
                case 6:
                    back = true;
                    break;
                default:
                    System.out.println("\nInvalid choice. Please try again.");
            }
        }
    }

    private static void enrollStudent() {
        System.out.println("\n--- Enroll Student in Course ---");

        try {
            int studentId = getIntInput("Enter student ID: ");
            int courseId = getIntInput("Enter course ID: ");

            Enrollment enrollment = enrollmentService.enrollStudent(studentId, courseId);

            System.out.println("\nStudent enrolled successfully!");
            System.out.println(enrollment);
        } catch (EntityNotFoundException | IllegalStateException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Error in enrolling student: " + e.getMessage());
        }
    }

    private static void viewEnrollmentsByStudent() {
        System.out.println("\n--- View Enrollments by Student ---");
        int studentId = getIntInput("Enter student ID: ");

        try {
            List<Enrollment> enrollments = enrollmentService.getEnrollmentsByStudent(studentId);

            if (enrollments.isEmpty()) {
                System.out.println("No enrollments found for this student.");
                return;
            }

            System.out.println("\nEnrollments for Student ID: " + studentId);
            enrollments.forEach(
                    e -> System.out.println(e.toString())
            );
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void markEnrollmentCompleted() {
        System.out.println("\n--- Mark Enrollment as Completed ---");
        int enrollmentId = getIntInput("Enter enrollment ID: ");

        try {
            boolean success = enrollmentService.markEnrollmentCompleted(enrollmentId);

            if (success) {
                System.out.println("Enrollment marked as COMPLETED successfully!");
            } else {
                System.out.println("Enrollment is already COMPLETED.");
            }
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void markEnrollmentCancelled() {
        System.out.println("\n--- Mark Enrollment as Cancelled ---");
        int enrollmentId = getIntInput("Enter enrollment ID: ");

        try {
            boolean success = enrollmentService.markEnrollmentCancelled(enrollmentId);

            if (success) {
                System.out.println("Enrollment marked as CANCELLED successfully!");
            } else {
                System.out.println("Enrollment is already CANCELLED.");
            }
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
