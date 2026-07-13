package repository;

import exception.DuplicateEntityException;
import exception.EntityNotFoundException;
import model.Student;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * In-memory store for students.
 * AI-assisted: repository pattern replaces public static lists (Version A DataStore).
 */
public class StudentRepository {

    private final List<Student> students = new ArrayList<>();

    public void add(Student student) {
        if (existsById(student.getStudentId())) {
            throw new DuplicateEntityException(
                    "Student with ID " + student.getStudentId() + " already exists.");
        }
        students.add(student);
    }

    public Optional<Student> findById(int studentId) {
        return students.stream()
                .filter(s -> s.getStudentId() == studentId)
                .findFirst();
    }

    public Student getById(int studentId) {
        return findById(studentId).orElseThrow(() ->
                new EntityNotFoundException("Student not found with ID: " + studentId));
    }

    public boolean existsById(int studentId) {
        return findById(studentId).isPresent();
    }

    public List<Student> findAll() {
        return Collections.unmodifiableList(students);
    }

    public boolean isEmpty() {
        return students.isEmpty();
    }
}
