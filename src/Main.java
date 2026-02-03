import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        while (true) {
            // Display menu
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = 0;

            // Handle invalid number input
            try {
                choice = sc.nextInt();
                sc.nextLine(); // consume newline
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine(); // clear scanner buffer
                continue;
            }

            try {
                switch (choice) {

                    case 1: // Add Student
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Age: ");
                        int age = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Grade: ");
                        double grade = sc.nextDouble();
                        sc.nextLine();

                        Student s = new Student(id, name, age, grade);
                        manager.addStudent(s);
                        break;

                    case 2: // View all students
                        manager.displayAllStudents();
                        break;

                    case 3: // Search Student
                        System.out.print("Enter ID to search: ");
                        int searchId = sc.nextInt();
                        sc.nextLine();
                        Student found = manager.findStudentById(searchId);
                        System.out.println("Found: " + found);
                        break;

                    case 4: // Update Student
                        System.out.print("Enter ID to update: ");
                        int updateId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter new Name: ");
                        String newName = sc.nextLine();

                        System.out.print("Enter new Age: ");
                        int newAge = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter new Grade: ");
                        double newGrade = sc.nextDouble();
                        sc.nextLine();

                        manager.updateStudent(updateId, newName, newAge, newGrade);
                        break;

                    case 5: // Delete Student
                        System.out.print("Enter ID to delete: ");
                        int deleteId = sc.nextInt();
                        sc.nextLine();
                        manager.removeStudent(deleteId);
                        break;

                    case 6: // Exit
                        System.out.println("Exiting...");
                        sc.close();
                        System.exit(0);
                        break;

                    default:
                        System.out.println("Invalid choice! Enter 1-6.");
                        break;
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
