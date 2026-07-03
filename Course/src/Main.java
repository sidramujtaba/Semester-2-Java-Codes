import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Course course = null;
        int choice;

        System.out.println("=== Course Management System ===\n");

        do {
            // Display menu
            System.out.println("\nMenu:");
            System.out.println("1. Create a course");
            System.out.println("2. Add Student");
            System.out.println("3. Remove Student");
            System.out.println("4. Display Students");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            // Handle invalid input
            while (!scanner.hasNextInt()) {
                System.out.print("Invalid input! Please enter a number (1-5): ");
                scanner.next();
            }
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    // Create a course
                    System.out.print("Enter course name: ");
                    String courseName = scanner.nextLine();
                    course = new Course(courseName);
                    System.out.println("Course '" + courseName + "' created successfully!");
                    break;

                case 2:
                    // Add Student
                    if (course == null) {
                        System.out.println("Please create a course first (Option 1)!");
                        break;
                    }
                    System.out.print("Enter student name to add: ");
                    String studentToAdd = scanner.nextLine();
                    course.addStudent(studentToAdd);
                    System.out.println(studentToAdd + " added successfully!");
                    System.out.println("Total students: " + course.getNumberOfStudents());
                    break;

                case 3:
                    // Remove Student
                    if (course == null) {
                        System.out.println("Please create a course first (Option 1)!");
                        break;
                    }
                    if (course.getNumberOfStudents() == 0) {
                        System.out.println("No students enrolled to remove!");
                        break;
                    }
                    System.out.print("Enter student name to remove: ");
                    String studentToRemove = scanner.nextLine();
                    int beforeCount = course.getNumberOfStudents();
                    course.dropStudent(studentToRemove);
                    int afterCount = course.getNumberOfStudents();
                    if (beforeCount == afterCount) {
                        System.out.println("Student '" + studentToRemove + "' not found!");
                    } else {
                        System.out.println(studentToRemove + " removed successfully!");
                        System.out.println("Total students: " + afterCount);
                    }
                    break;

                case 4:
                    // Display Students
                    if (course == null) {
                        System.out.println("Please create a course first (Option 1)!");
                        break;
                    }
                    String[] students = course.getStudents();
                    if (students.length == 0) {
                        System.out.println("No students enrolled in this course.");
                    } else {
                        System.out.println("\nEnrolled Students in " + course.getCourseName() + ":");
                        for (int i = 0; i < students.length; i++) {
                            System.out.println((i + 1) + ". " + students[i]);
                        }
                        System.out.println("Total: " + course.getNumberOfStudents() + " students");
                    }
                    break;

                case 5:
                    // Exit
                    System.out.println("Thank you for using the Course Management System. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Please enter a number between 1 and 5.");
            }
        } while (choice != 5);

        scanner.close();
    }
}