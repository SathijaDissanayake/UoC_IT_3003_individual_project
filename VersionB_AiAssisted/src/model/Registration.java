package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Links a student to a course and records when registration occurred.
 * AI-assisted: added registration timestamp for clearer audit trail.
 */
public class Registration {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private final Student student;
    private final Course course;
    private final LocalDateTime registeredAt;

    public Registration(Student student, Course course) {
        this.student = student;
        this.course = course;
        this.registeredAt = LocalDateTime.now();
    }

    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }

    public LocalDateTime getRegisteredAt() {
        return registeredAt;
    }

    @Override
    public String toString() {
        return String.format("%s  | Registered: %s",
                course.toString(), registeredAt.format(FORMATTER));
    }
}
