import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Student> students = new ArrayList<>();

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n===== STUDENT RESULT ANALYZER =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Student Results");
            System.out.println("3. Search Student");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addStudents();
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);
    }

    // Add student details
    static void addStudents() {

        while (true) {

            System.out.print("\nEnter USN (0 to stop): ");
            String usn = sc.nextLine();

            // BREAK statement
            if (usn.equals("0")) {

                System.out.println("Student entry stopped!");
                break;
            }

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Attendance (Present/Absent): ");
            String attendance = sc.nextLine();

            // CONTINUE statement
            if (attendance.equalsIgnoreCase("Absent")) {

                System.out.println("Student is absent. Skipping...");
                continue;
            }

            System.out.print("Enter Java Marks: ");
            int javaMarks = sc.nextInt();

            System.out.print("Enter Maths Marks: ");
            int mathsMarks = sc.nextInt();

            System.out.print("Enter Physics Marks: ");
            int physicsMarks = sc.nextInt();

            sc.nextLine();

            Student s = new Student(
                usn, name, javaMarks, mathsMarks, physicsMarks
            );

            students.add(s);

            System.out.println("Student added successfully!");
        }
    }

    // Display all student results
    static void displayStudents() {

        if (students.isEmpty()) {

            System.out.println("No student records found!");
            return;
        }

        for (Student s : students) {

            System.out.println("\n===== STUDENT DETAILS =====");

            s.displayDetails();

            System.out.println("Total Marks: " + s.calculateTotal());

            System.out.println("Average: " + s.calculateAverage());

            System.out.println("Result: " + s.calculateResult());
        }
    }

    // Search student using USN
    static void searchStudent() {

        if (students.isEmpty()) {

            System.out.println("No student records found!");
            return;
        }

        System.out.print("Enter USN to search: ");
        String searchUSN = sc.nextLine();

        for (Student s : students) {

            if (s.usn.equalsIgnoreCase(searchUSN)) {

                System.out.println("\nStudent Found!");

                s.displayDetails();

                System.out.println("Total Marks: " + s.calculateTotal());

                System.out.println("Average: " + s.calculateAverage());

                System.out.println("Result: " + s.calculateResult());

                return;
            }
        }

        System.out.println("Student not found!");
    }
}
