package service;

import data.DataStore;
import model.Student;

import java.util.Scanner;

public class StudentService {

    Scanner sc = new Scanner(System.in);

    public void addStudent() {

        System.out.println("\n--- Register Student ---");

        System.out.print("Student ID : ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Name : ");
        String name = sc.nextLine();

        System.out.print("Email : ");
        String email = sc.nextLine();

        Student student = new Student(id, name, email);

        DataStore.students.add(student);

        System.out.println("Student Registered Successfully!");

    }

    public void viewStudents() {

        if (DataStore.students.isEmpty()) {

            System.out.println("No Students Found.");
            return;

        }

        System.out.println("\n===== Students =====");

        for (Student student : DataStore.students) {

            System.out.println("-------------------------");
            System.out.println(student);

        }

    }

    public Student findStudentById(int id) {

        for (Student student : DataStore.students) {

            if (student.getStudentId() == id) {

                return student;

            }

        }

        return null;

    }

}