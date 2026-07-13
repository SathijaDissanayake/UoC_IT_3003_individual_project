import java.util.Scanner;

import service.CourseService;
import service.RegistrationService;
import service.StudentService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        RegistrationService registrationService =
                new RegistrationService(studentService, courseService);

        int choice;

        do {

            System.out.println("\n==============================");
            System.out.println(" COURSE REGISTRATION SYSTEM");
            System.out.println("==============================");
            System.out.println("1. Register Student");
            System.out.println("2. Add Course");
            System.out.println("3. View Students");
            System.out.println("4. View Courses");
            System.out.println("5. Register Student to Course");
            System.out.println("6. View Student Courses");
            System.out.println("7. Drop Course");
            System.out.println("8. Exit");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    studentService.addStudent();
                    break;

                case 2:
                    courseService.addCourse();
                    break;

                case 3:
                    studentService.viewStudents();
                    break;

                case 4:
                    courseService.viewCourses();
                    break;

                case 5:
                    registrationService.registerCourse();
                    break;

                case 6:
                    registrationService.viewStudentCourses();
                    break;

                case 7:
                    registrationService.dropCourse();
                    break;

                case 8:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 8);

        sc.close();
    }
}