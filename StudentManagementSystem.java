import java.util.ArrayList;
import java.util.Scanner;

// ─────────────────────────────────────────────
//  Student class — holds one student's data
// ─────────────────────────────────────────────
class Student {
    int    id;
    String name;
    double marks;

    // Constructor
    Student(int id, String name, double marks) {
        this.id    = id;
        this.name  = name;
        this.marks = marks;
    }

    // Helper: convert marks → grade
    String getGrade() {
        if (marks >= 90) return "A+";
        if (marks >= 80) return "A";
        if (marks >= 70) return "B";
        if (marks >= 60) return "C";
        if (marks >= 50) return "D";
        return "F";
    }

    // Pretty-print one student row
    void display() {
        System.out.printf("  ID: %-5d | Name: %-20s | Marks: %-6.1f | Grade: %s%n",
                id, name, marks, getGrade());
    }
}

// ─────────────────────────────────────────────
//  Main application class
// ─────────────────────────────────────────────
public class StudentManagementSystem {

    // Shared list and scanner used throughout
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    // ── Entry point ──────────────────────────
    public static void main(String[] args) {

        // Pre-load two sample students so the app isn't empty on first run
        students.add(new Student(101, "Alice Johnson", 88.5));
        students.add(new Student(102, "Bob Smith",     72.0));

        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║   STUDENT MANAGEMENT SYSTEM  v1.0   ║");
        System.out.println("╚══════════════════════════════════════╝");

        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewAllStudents();
                case 3 -> deleteStudent();
                case 4 -> updateStudent();
                case 5 -> { System.out.println("\n  Goodbye! 👋\n"); running = false; }
                default -> System.out.println("  ⚠  Invalid choice. Please enter 1–5.\n");
            }
        }

        sc.close();
    }

    // ── Menu ─────────────────────────────────
    static void printMenu() {
        System.out.println("┌──────────────────────────────────────┐");
        System.out.println("│              MAIN MENU               │");
        System.out.println("├──────────────────────────────────────┤");
        System.out.println("│  1. Add Student                      │");
        System.out.println("│  2. View All Students                │");
        System.out.println("│  3. Delete Student by ID             │");
        System.out.println("│  4. Update Student Details           │");
        System.out.println("│  5. Exit                             │");
        System.out.println("└──────────────────────────────────────┘");
    }

    // ── Feature 1: Add Student ────────────────
    static void addStudent() {
        System.out.println("\n--- ADD STUDENT ---");

        int id = readInt("Enter Student ID: ");

        // Check for duplicate ID
        if (findStudentById(id) != null) {
            System.out.println("  ⚠  A student with ID " + id + " already exists.\n");
            return;
        }

        System.out.print("Enter Student Name : ");
        String name = sc.nextLine().trim();

        double marks = readDouble("Enter Marks (0-100): ");
        if (marks < 0 || marks > 100) {
            System.out.println("  ⚠  Marks must be between 0 and 100.\n");
            return;
        }

        students.add(new Student(id, name, marks));
        System.out.println("  ✔  Student added successfully!\n");
    }

    // ── Feature 2: View All Students ─────────
    static void viewAllStudents() {
        System.out.println("\n--- ALL STUDENTS ---");

        if (students.isEmpty()) {
            System.out.println("  No students found.\n");
            return;
        }

        System.out.println("  Total students: " + students.size());
        System.out.println("  " + "─".repeat(62));

        for (Student s : students) {
            s.display();
        }

        System.out.println("  " + "─".repeat(62));
        System.out.println();
    }

    // ── Feature 3: Delete Student ─────────────
    static void deleteStudent() {
        System.out.println("\n--- DELETE STUDENT ---");

        int id = readInt("Enter Student ID to delete: ");
        Student target = findStudentById(id);

        if (target == null) {
            System.out.println("  ⚠  No student found with ID " + id + ".\n");
            return;
        }

        System.out.print("  Are you sure you want to delete \"" + target.name + "\"? (y/n): ");
        String confirm = sc.nextLine().trim();

        if (confirm.equalsIgnoreCase("y")) {
            students.remove(target);
            System.out.println("  ✔  Student deleted successfully!\n");
        } else {
            System.out.println("  Deletion cancelled.\n");
        }
    }

    // ── Feature 4: Update Student ─────────────
    static void updateStudent() {
        System.out.println("\n--- UPDATE STUDENT ---");

        int id = readInt("Enter Student ID to update: ");
        Student target = findStudentById(id);

        if (target == null) {
            System.out.println("  ⚠  No student found with ID " + id + ".\n");
            return;
        }

        System.out.println("  Current details:");
        target.display();

        System.out.print("\n  Enter new name (press Enter to keep \"" + target.name + "\"): ");
        String newName = sc.nextLine().trim();
        if (!newName.isEmpty()) target.name = newName;

        System.out.print("  Enter new marks (press Enter to keep " + target.marks + "): ");
        String marksInput = sc.nextLine().trim();
        if (!marksInput.isEmpty()) {
            try {
                double newMarks = Double.parseDouble(marksInput);
                if (newMarks < 0 || newMarks > 100) {
                    System.out.println("  ⚠  Invalid marks. Keeping original value.");
                } else {
                    target.marks = newMarks;
                }
            } catch (NumberFormatException e) {
                System.out.println("  ⚠  Invalid input. Keeping original marks.");
            }
        }

        System.out.println("  ✔  Student updated successfully!");
        System.out.println("  Updated details:");
        target.display();
        System.out.println();
    }

    // ── Utility: find student by ID ───────────
    static Student findStudentById(int id) {
        for (Student s : students) {
            if (s.id == id) return s;
        }
        return null;          // not found
    }

    // ── Utility: safe integer read ────────────
    static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("  ⚠  Please enter a valid integer.");
            }
        }
    }

    // ── Utility: safe double read ─────────────
    static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("  ⚠  Please enter a valid number.");
            }
        }
    }
}