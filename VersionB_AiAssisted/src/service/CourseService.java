package service;

import exception.DuplicateEntityException;
import exception.ValidationException;
import model.Course;
import repository.CourseRepository;
import util.ConsoleInput;

/**
 * Course-related business operations and console interaction.
 * AI-assisted: credit validation and duplicate course ID prevention.
 */
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public void addCourse() {
        System.out.println("\n--- Add Course ---");

        try {
            int id = ConsoleInput.readPositiveInt("Course ID: ");
            String name = ConsoleInput.readNonBlank("Course Name: ");
            int credits = ConsoleInput.readPositiveInt("Credits: ");

            if (credits > 6) {
                throw new ValidationException("Credits cannot exceed 6 for a single course.");
            }

            Course course = new Course(id, name, credits);
            courseRepository.add(course);

            System.out.println("Course added successfully.");
        } catch (DuplicateEntityException | ValidationException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    public void viewCourses() {
        System.out.println("\n===== Courses =====");

        if (courseRepository.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }

        for (Course course : courseRepository.findAll()) {
            System.out.println(course);
        }
    }

    public Course getCourseOrThrow(int courseId) {
        return courseRepository.getById(courseId);
    }
}
