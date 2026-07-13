package repository;

import exception.DuplicateEntityException;
import exception.EntityNotFoundException;
import model.Registration;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * In-memory store for course registrations.
 * AI-assisted: duplicate prevention and stream-based queries.
 */
public class RegistrationRepository {

    private final List<Registration> registrations = new ArrayList<>();

    public void add(Registration registration) {
        int studentId = registration.getStudent().getStudentId();
        int courseId = registration.getCourse().getCourseId();

        if (find(studentId, courseId).isPresent()) {
            throw new DuplicateEntityException(
                    "Student " + studentId + " is already registered for course " + courseId + ".");
        }
        registrations.add(registration);
    }

    public Optional<Registration> find(int studentId, int courseId) {
        return registrations.stream()
                .filter(r -> r.getStudent().getStudentId() == studentId
                        && r.getCourse().getCourseId() == courseId)
                .findFirst();
    }

    public List<Registration> findByStudentId(int studentId) {
        return registrations.stream()
                .filter(r -> r.getStudent().getStudentId() == studentId)
                .collect(Collectors.toList());
    }

    public void remove(int studentId, int courseId) {
        Registration registration = find(studentId, courseId).orElseThrow(() ->
                new EntityNotFoundException(
                        "No registration found for student " + studentId
                                + " and course " + courseId + "."));
        registrations.remove(registration);
    }

    public List<Registration> findAll() {
        return Collections.unmodifiableList(registrations);
    }
}
