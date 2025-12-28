package com.airtibe.learntrack.service;

import com.airtibe.learntrack.entity.Student;
import com.airtibe.learntrack.exception.EntityNotFoundException;
import com.airtibe.learntrack.repository.StudentRepository;

import java.util.List;

import static com.airtibe.learntrack.util.InputValidator.getIntInput;

public class StudentService {
    private final StudentRepository repository;

    public StudentService(){
        this.repository = new StudentRepository();
    }

    public void addStudent(Student student) {
        repository.save(student);
    }

    public void getStudentById() {
        System.out.println("\n--- Search Student ---");
        int id = getIntInput("Enter student ID: ");
        try{
            Student student = repository.findById(id);
            if (student == null) {
                throw new EntityNotFoundException("Student not found with ID: " + id);
            }
            System.out.println(student);

        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (Exception e){
            System.out.println("Error: " + e.getMessage());
        }

    }

    public Student findStudentById(int id) throws EntityNotFoundException {
        Student student = repository.findById(id);
        if (student == null) {
            throw new EntityNotFoundException("Student with ID " + id + " not found");
        }
        return student;
    }

    public void listStudents() {
        List<Student> students = repository.findAll();
        if(students.isEmpty()){
            System.out.println("No students available");
            return;
        }
        students.forEach(
                s -> System.out.println(s.toString())
        );
    }

    public void deactivateStudent(){
        System.out.println("\n--- Deactivate Student ---");
        int id = getIntInput("Enter student ID to deactivate: ");

        Student student = repository.findById(id);
        if (student != null) {
            if (!student.isActive()) {
                System.out.println("Student is already inactive.");
            } else {
                student.setActive(false);
                System.out.println("Student deactivated successfully!");
            }
        } else {
            System.out.println("Student not found.");
        }
    }

    public void activateStudent(){
        System.out.println("\n--- Activate Student ---");
        int id = getIntInput("Enter student ID to activate: ");

        Student student = repository.findById(id);
        if (student != null) {
            if (student.isActive()) {
                System.out.println("Student is already active.");
            } else {
                student.setActive(true);
                System.out.println("Student activated successfully!");
            }
        } else {
            System.out.println("Student not found.");
        }
    }
}
