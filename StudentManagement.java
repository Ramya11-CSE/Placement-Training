import java.util.*;
public class StudentManagement {
    private int id;
    private String name;
    private String department;
    private double marks;
    public StudentManagement() {
        id = 0;
        name = "";
        department = "";
        marks = 0;
    }
    public StudentManagement(int id, String name, String department, double marks) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.marks = marks;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getMarks() {
        return marks;
    }

    // Setters
    public void setId(int id) {
        if (id > 0) {
            this.id = id;
        }
    }

    public void setName(String name) {
        if (name != null && !name.isBlank()) {
            this.name = name;
        }
    }

    public void setDepartment(String department) {
        if (department != null && !department.isBlank()) {
            this.department = department;
        }
    }

    public void setMarks(double marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        }
    }

    // Display student details
    public void display() {
        System.out.println("Student ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Marks: " + marks);

        if (marks >= 40) {
            System.out.println("Result: Passed");
        } else {
            System.out.println("Result: Failed");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentManagement[] students = new StudentManagement[100];

        int count = 0;
        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Marks");
            System.out.println("5. Find Topper");
            System.out.println("6. Display Passed Students");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1: {
                    if (count == 100) {
                        System.out.println("Student array is full!");
                        break;
                    }

                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();

                    boolean duplicate = false;

                    for (int i = 0; i < count; i++) {
                        if (students[i].getId() == id) {
                            duplicate = true;
                            break;
                        }
                    }

                    if (id <= 0 || duplicate) {
                        System.out.println("Invalid or duplicate ID!");
                        break;
                    }

                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    if (name.isBlank() || dept.isBlank()) {
                        System.out.println("Name and Department cannot be empty!");
                        break;
                    }

                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();

                    if (marks < 0 || marks > 100) {
                        System.out.println("Invalid Marks!");
                        break;
                    }

                    students[count] = new StudentManagement(id, name, dept, marks);
                    count++;

                    System.out.println("Student added successfully!");
                    break;
                }

                case 2: {
                    if (count == 0) {
                        System.out.println("No student records found!");
                    } else {
                        System.out.println("\n===== STUDENT DETAILS =====");

                        for (int i = 0; i < count; i++) {
                            students[i].display();
                            System.out.println();
                        }
                    }
                    break;
                }

                case 3: {
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();

                    boolean found = false;

                    for (int i = 0; i < count; i++) {
                        if (students[i].getId() == id) {
                            System.out.println("\nStudent Found!");
                            students[i].display();
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found!");
                    }
                    break;
                }

                case 4: {
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();

                    boolean found = false;

                    for (int i = 0; i < count; i++) {
                        if (students[i].getId() == id) {

                            System.out.print("Enter New Marks: ");
                            double newMarks = sc.nextDouble();

                            if (newMarks >= 0 && newMarks <= 100) {
                                students[i].setMarks(newMarks);
                                System.out.println("Marks updated successfully!");
                            } else {
                                System.out.println("Invalid Marks!");
                            }

                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found!");
                    }
                    break;
                }

                case 5: {
                    if (count == 0) {
                        System.out.println("No student records found!");
                    } else {
                        int topper = 0;

                        for (int i = 1; i < count; i++) {
                            if (students[i].getMarks() >
                                students[topper].getMarks()) {
                                topper = i;
                            }
                        }

                        System.out.println("\n===== TOPPER DETAILS =====");
                        students[topper].display();
                    }
                    break;
                }

                case 6: {
                    boolean passed = false;

                    System.out.println("\n===== PASSED STUDENTS =====");

                    for (int i = 0; i < count; i++) {
                        if (students[i].getMarks() >= 40) {
                            students[i].display();
                            System.out.println();
                            passed = true;
                        }
                    }

                    if (!passed) {
                        System.out.println("No students have passed!");
                    }
                    break;
                }

                case 7:
                    System.out.println("Exiting Student Management System.");
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 7);

        sc.close();
    }
}
