package model;

/**
 * Represents a student in the course registration system.
 * AI-assisted: generated with encapsulation, validation-friendly fields, and toString.
 */
public class Student {

    private final int studentId;
    private String name;
    private String email;

    public Student(int studentId, String name, String email) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return String.format("ID: %-6d | Name: %-20s | Email: %s", studentId, name, email);
    }
}
