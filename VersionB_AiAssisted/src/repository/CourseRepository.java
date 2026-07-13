package repository;

import exception.DuplicateEntityException;
import exception.EntityNotFoundException;
import model.Course;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * In-memory store for courses.
 * AI-assisted: encapsulated list with Optional lookups and duplicate checks.
 */
public class CourseRepository {

    private final List<Course> courses = new ArrayList<>();

    public void add(Course course) {
        if (existsById(course.getCourseId())) {
            throw new DuplicateEntityException(
                    "Course with ID " + course.getCourseId() + " already exists.");
        }
        courses.add(course);
    }

    public Optional<Course> findById(int courseId) {
        return courses.stream()
                .filter(c -> c.getCourseId() == courseId)
                .findFirst();
    }

    public Course getById(int courseId) {
        return findById(courseId).orElseThrow(() ->
                new EntityNotFoundException("Course not found with ID: " + courseId));
    }

    public boolean existsById(int courseId) {
        return findById(courseId).isPresent();
    }

    public List<Course> findAll() {
        return Collections.unmodifiableList(courses);
    }

    public boolean isEmpty() {
        return courses.isEmpty();
    }
}
