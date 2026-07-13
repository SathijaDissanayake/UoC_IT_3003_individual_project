package model;

/**
 * Represents a course that students can register for.
 * AI-assisted: immutable ID, formatted display output.
 */
public class Course {

    private final int courseId;
    private String courseName;
    private int credits;

    public Course(int courseId, String courseName, int credits) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.credits = credits;
    }

    public int getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    @Override
    public String toString() {
        return String.format("ID: %-6d | Course: %-25s | Credits: %d",
                courseId, courseName, credits);
    }
}
