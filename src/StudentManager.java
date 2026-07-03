import java.util.ArrayList;
import java.util.Scanner;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    private int nextId = 1;

    // ==========================
    // Show Menu
    // ==========================
    public void showMenu() {

        System.out.println("\n====================================");
        System.out.println("   STUDENT MANAGEMENT SYSTEM");
        System.out.println("====================================");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
        System.out.print("Enter your choice: ");
    }

    // ==========================
    // Add Student
    // ==========================
    public void addStudent() {

        System.out.print("Enter Roll Number: ");
        String rollNo = scanner.nextLine().trim();

        if (rollNo.isEmpty()) {
            System.out.println("Roll Number cannot be empty.");
            return;
        }

        if (isDuplicateRollNo(rollNo)) {
            System.out.println("Roll Number already exists.");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }

        System.out.print("Enter Course: ");
        String course = scanner.nextLine().trim();

        if (course.isEmpty()) {
            System.out.println("Course cannot be empty.");
            return;
        }

        System.out.print("Enter Marks (0-100): ");

        int marks;

        try {
            marks = Integer.parseInt(scanner.nextLine());

            if (marks < 0 || marks > 100) {
                System.out.println("Marks must be between 0 and 100.");
                return;
            }

        } catch (Exception e) {
            System.out.println("Invalid marks.");
            return;
        }

        Student student = new Student(nextId++, name, rollNo, course, marks);

        students.add(student);

        System.out.println("\nStudent Added Successfully.");
    }

    // ==========================
    // View Students
    // ==========================
    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("\nNo students available.");
            return;
        }

        System.out.println("\n=================================================================================");
        System.out.printf("%-5s %-15s %-15s %-15s %-5s%n",
                "ID", "NAME", "ROLL NO", "COURSE", "MARKS");
        System.out.println("=================================================================================");

        for (Student student : students) {
            System.out.println(student);
        }
    }

    // ==========================
    // Search Student
    // ==========================
    public void searchStudent() {

        System.out.print("Enter Roll Number: ");
        String roll = scanner.nextLine();

        for (Student student : students) {

            if (student.getRollNo().equalsIgnoreCase(roll)) {

                System.out.println("\nStudent Found");
                System.out.println("----------------------------------------------");
                System.out.println(student);
                return;
            }

        }

        System.out.println("Student not found.");
    }

    // ==========================
    // Update Student
    // ==========================
    public void updateStudent() {

        System.out.print("Enter Roll Number: ");
        String roll = scanner.nextLine();

        for (Student student : students) {

            if (student.getRollNo().equalsIgnoreCase(roll)) {

                System.out.print("New Name: ");
                student.setName(scanner.nextLine());

                System.out.print("New Course: ");
                student.setCourse(scanner.nextLine());

                System.out.print("New Marks: ");

                try {

                    int marks = Integer.parseInt(scanner.nextLine());

                    if (marks < 0 || marks > 100) {
                        System.out.println("Marks must be between 0 and 100.");
                        return;
                    }

                    student.setMarks(marks);

                } catch (Exception e) {
                    System.out.println("Invalid Marks.");
                    return;
                }

                System.out.println("Student Updated Successfully.");

                return;

            }

        }

        System.out.println("Student not found.");

    }

    // ==========================
    // Delete Student
    // ==========================
    public void deleteStudent() {

        System.out.print("Enter Roll Number: ");
        String roll = scanner.nextLine();

        for (Student student : students) {

            if (student.getRollNo().equalsIgnoreCase(roll)) {

                students.remove(student);

                System.out.println("Student Deleted Successfully.");

                return;
            }

        }

        System.out.println("Student not found.");

    }

    // ==========================
    // Duplicate Roll Number
    // ==========================
    private boolean isDuplicateRollNo(String rollNo) {

        for (Student student : students) {

            if (student.getRollNo().equalsIgnoreCase(rollNo)) {
                return true;
            }

        }

        return false;
    }

    // ==========================
    // Start Application
    // ==========================
    public void start() {

        while (true) {

            showMenu();

            int choice;

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid Choice.");
                continue;
            }

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    System.out.println("Thank You!");
                    return;

                default:
                    System.out.println("Invalid Choice.");
            }

        }

    }

}