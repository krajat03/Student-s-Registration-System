import Models.Student;
import Service.IStudentService;
import Service.StudentServiceImpl;

import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final IStudentService studentService =
            new StudentServiceImpl();

    public static void main(String[] args) {
        while (true) {
            displayMenu();
            System.out.print("-> Enter an option: ");

            try {

                // ONLY ONE nextLine() here
                String input = sc.nextLine().trim();

                if (input.isEmpty()) {
                    System.out.println("Please enter an option.");
                    continue;
                }

                int option = Integer.parseInt(input);

                switch (option) {

                    case 1:
                        registerStudent();
                        break;

                    case 2:
                        removeStudent();
                        break;

                    case 3:
                        displayStudents();
                        break;

                    case 4:
                        getStudentDetails();
                        break;

                    case 5:
                        System.out.println(
                                "Thank you for using Student Registration System."
                        );
                        sc.close();
                        return;

                    default:
                        System.out.println(
                                "Invalid choice! Please try again."
                        );
                }

            } catch (NumberFormatException e) {

                System.out.println(
                        "### Error: Please enter a valid option."
                );

            } catch (Exception e) {

                System.out.println(
                        "### Error: " + e.getMessage()
                );
            }

            System.out.println();
        }
    }

    private static void displayMenu() {

        System.out.println("=================================");
        System.out.println("     STUDENT REGISTRATION SYSTEM");
        System.out.println("=================================");
        System.out.println("1. Register Student");
        System.out.println("2. Remove Student");
        System.out.println("3. Display All Students");
        System.out.println("4. Student Details");
        System.out.println("5. Exit");
        System.out.println("=================================");
    }

    public static void registerStudent() {

        System.out.print("-> Enter student name: ");
        String name = sc.nextLine().trim();

        System.out.print("-> Enter class: ");
        int cls = Integer.parseInt(sc.nextLine().trim());

        System.out.print("-> Enter section: ");
        char section = sc.nextLine().trim().charAt(0);

        System.out.print("-> Enter email id: ");
        String emailId = sc.nextLine().trim();

        System.out.print("-> Enter age: ");
        int age = Integer.parseInt(sc.nextLine().trim());

        System.out.print("-> Enter phone number: ");
        String phoneNumber = sc.nextLine().trim();

        System.out.print("-> Enter gender: ");
        String gender = sc.nextLine().trim();

        String rollNumber = studentService.generateRollNumber();

        Student student = new Student(
                rollNumber,
                name,
                cls,
                section,
                emailId,
                age,
                phoneNumber,
                gender
        );

        studentService.addStudent(student);

        System.out.println("Student registered successfully!");
    }

    public static void removeStudent() {
        System.out.print("-> Enter Roll Number: ");
        String id = sc.nextLine().trim();

        studentService.removeStudent(id);
    }

    public static void displayStudents() {
        studentService.displayAllStudents();
    }

    public static void getStudentDetails() {
        System.out.print("-> Enter Roll Number: ");
        String id = sc.nextLine().trim();
        studentService.studentDetail(id);
    }
}