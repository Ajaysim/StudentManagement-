import java.util.ArrayList;
import java.util.Scanner;

class Student {
    int id;
    String name;
    double marks;

    public Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Marks: " + marks;
    }
}

public class StudentManagement {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n----- Student Management Menu -----");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1: // Add student
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();

                    students.add(new Student(id, name, marks));
                    System.out.println("Student added successfully.");
                    break;

                case 2: // View all
                    if (students.isEmpty()) {
                        System.out.println("❌ No students found.");
                    } else {
                        System.out.println("📋 Student List:");
                        for (Student s : students) {
                            System.out.println(s);
                        }
                    }
                    break;

                case 3: // Update student
                    System.out.print("Enter student ID to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    boolean found = false;
                    for (Student s : students) {
                        if (s.id == updateId) {
                            System.out.print("Enter new Name: ");
                            s.name = sc.nextLine();

                            System.out.print("Enter new Marks: ");
                            s.marks = sc.nextDouble();

                            System.out.println(" Student updated successfully.");
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println(" Student with ID " + updateId + " not found.");
                    }
                    break;

                case 4: // Delete student
                    System.out.print("Enter student ID to delete: ");
                    int deleteId = sc.nextInt();

                    found = false;
                    for (int i = 0; i < students.size(); i++) {
                        if (students.get(i).id == deleteId) {
                            students.remove(i);
                            System.out.println(" Student deleted successfully.");
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Student with ID " + deleteId + " not found.");
                    }
                    break;

                case 5: // Exit
                    System.out.println(" Exiting program. Goodbye!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println(" Invalid choice. Try again.");
            }
        }
    }
}
