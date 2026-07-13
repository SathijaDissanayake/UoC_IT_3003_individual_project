package service;

import exception.DuplicateEntityException;
import exception.ValidationException;
import model.Student;
import repository.StudentRepository;
import util.ConsoleInput;

/**
 * Student-related business operations and console interaction.
 * AI-assisted: validation, duplicate ID checks, and repository usage.
 */
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public void addStudent() {
        System.out.println("\n--- Register Student ---");

        try {
            int id = ConsoleInput.readPositiveInt("Student ID: ");
            String name = ConsoleInput.readNonBlank("Name: ");
            String email = ConsoleInput.readEmail("Email: ");

            Student student = new Student(id, name, email);
            studentRepository.add(student);

            System.out.println("Student registered successfully.");
        } catch (DuplicateEntityException | ValidationException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    public void viewStudents() {
        System.out.println("\n===== Students =====");

        if (studentRepository.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student student : studentRepository.findAll()) {
            System.out.println(student);
        }
    }

    public Student getStudentOrThrow(int studentId) {
        return studentRepository.getById(studentId);
    }
}
