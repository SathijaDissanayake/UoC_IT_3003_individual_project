package service;

import exception.DuplicateEntityException;
import exception.EntityNotFoundException;
import model.Course;
import model.Registration;
import model.Student;
import repository.RegistrationRepository;
import util.ConsoleInput;

import java.util.List;

/**
 * Registration workflows: enrol, view, and drop courses.
 * AI-assisted: structured exception handling and duplicate registration checks.
 */
public class RegistrationService {

    private final StudentService studentService;
    private final CourseService courseService;
    private final RegistrationRepository registrationRepository;

    public RegistrationService(
            StudentService studentService,
            CourseService courseService,
            RegistrationRepository registrationRepository
    ) {
        this.studentService = studentService;
        this.courseService = courseService;
        this.registrationRepository = registrationRepository;
    }

    public void registerCourse() {
        System.out.println("\n--- Register Student To Course ---");

        try {
            int studentId = ConsoleInput.readPositiveInt("Enter Student ID: ");
            Student student = studentService.getStudentOrThrow(studentId);

            int courseId = ConsoleInput.readPositiveInt("Enter Course ID: ");
            Course course = courseService.getCourseOrThrow(courseId);

            Registration registration = new Registration(student, course);
            registrationRepository.add(registration);

            System.out.println("Student registered to course successfully.");
        } catch (EntityNotFoundException | DuplicateEntityException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    public void viewStudentCourses() {
        System.out.println("\n--- Student Courses ---");

        try {
            int studentId = ConsoleInput.readPositiveInt("Enter Student ID: ");
            studentService.getStudentOrThrow(studentId); // ensure student exists

            List<Registration> registrations =
                    registrationRepository.findByStudentId(studentId);

            if (registrations.isEmpty()) {
                System.out.println("No courses found for this student.");
                return;
            }

            System.out.println("Courses for student ID " + studentId + ":");
            for (Registration registration : registrations) {
                System.out.println(registration);
            }
        } catch (EntityNotFoundException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    public void dropCourse() {
        System.out.println("\n--- Drop Course ---");

        try {
            int studentId = ConsoleInput.readPositiveInt("Enter Student ID: ");
            int courseId = ConsoleInput.readPositiveInt("Enter Course ID: ");

            registrationRepository.remove(studentId, courseId);
            System.out.println("Course dropped successfully.");
        } catch (EntityNotFoundException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
}
