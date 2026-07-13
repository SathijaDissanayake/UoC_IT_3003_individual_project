import repository.CourseRepository;
import repository.RegistrationRepository;
import repository.StudentRepository;
import service.CourseService;
import service.RegistrationService;
import service.StudentService;
import util.ConsoleInput;

/**
 * Entry point for Version B — AI-Assisted Course Registration System.
 *
 * Manually written: menu labels and overall feature list (aligned with Version A).
 * AI-assisted: dependency wiring, safer menu input loop, and exception-safe exit.
 */
public class Main {

    public static void main(String[] args) {
        StudentRepository studentRepository = new StudentRepository();
        CourseRepository courseRepository = new CourseRepository();
        RegistrationRepository registrationRepository = new RegistrationRepository();

        StudentService studentService = new StudentService(studentRepository);
        CourseService courseService = new CourseService(courseRepository);
        RegistrationService registrationService = new RegistrationService(
                studentService, courseService, registrationRepository);

        int choice;

        do {
            printMenu();
            choice = ConsoleInput.readInt("Enter Choice: ");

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
                    System.out.println("Thank you for using the Course Registration System!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select 1–8.");
            }
        } while (choice != 8);
    }

    private static void printMenu() {
        System.out.println("\n==============================");
        System.out.println(" COURSE REGISTRATION SYSTEM");
        System.out.println("      (AI-Assisted Version)");
        System.out.println("==============================");
        System.out.println("1. Register Student");
        System.out.println("2. Add Course");
        System.out.println("3. View Students");
        System.out.println("4. View Courses");
        System.out.println("5. Register Student to Course");
        System.out.println("6. View Student Courses");
        System.out.println("7. Drop Course");
        System.out.println("8. Exit");
    }
}
