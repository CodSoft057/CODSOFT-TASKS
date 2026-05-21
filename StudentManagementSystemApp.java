import java.io.*;
import java.util.*;

// Student class
class Student implements Serializable {
    private String name;
    private int rollNo;
    private String grade;

    public Student(String name, int rollNo, String grade) {
        this.name = name;
        this.rollNo = rollNo;
        this.grade = grade;
    }

    public int getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public void display() {
        System.out.println("Roll No: " + rollNo +
                ", Name: " + name +
                ", Grade: " + grade);
    }
}

// Student Management System
class StudentManagementSystem {

    private ArrayList<Student> students;
    private final String FILE_NAME = "students.txt";

    public StudentManagementSystem() {
        students = new ArrayList<>();
        loadFromFile();
    }

    // Add student
    public void addStudent(Student s) {
        students.add(s);
        saveToFile();
    }

    // Remove student
    public void removeStudent(int rollNo) {
        boolean found = false;

        Iterator<Student> it = students.iterator();
        while (it.hasNext()) {
            Student s = it.next();
            if (s.getRollNo() == rollNo) {
                it.remove();
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Student removed successfully!");
            saveToFile();
        } else {
            System.out.println("Student not found!");
        }
    }

    // Search student
    public void searchStudent(int rollNo) {
        for (Student s : students) {
            if (s.getRollNo() == rollNo) {
                s.display();
                return;
            }
        }
        System.out.println("Student not found!");
    }

    // Display all students
    public void displayAll() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student s : students) {
            s.display();
        }
    }

    // Edit student
    public void editStudent(int rollNo, String newName, String newGrade) {
        for (Student s : students) {
            if (s.getRollNo() == rollNo) {
                s.setName(newName);
                s.setGrade(newGrade);
                System.out.println("Student updated successfully!");
                saveToFile();
                return;
            }
        }
        System.out.println("Student not found!");
    }

    // Save to file
    public void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(students);
        } catch (Exception e) {
            System.out.println("Error saving data!");
        }
    }

    // Load from file
    @SuppressWarnings("unchecked")
    public void loadFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            students = (ArrayList<Student>) ois.readObject();
        } catch (Exception e) {
            students = new ArrayList<>();
        }
    }
}

// Main class
public class StudentManagementSystemApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManagementSystem sms = new StudentManagementSystem();

        int choice;

        System.out.println("====================================");
        System.out.println("  STUDENT MANAGEMENT SYSTEM");
        System.out.println("====================================");

        do {
            System.out.println("\n1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Search Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Edit Student");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Roll No: ");
                    int roll = sc.nextInt();

                    sc.nextLine(); // consume newline

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Grade: ");
                    String grade = sc.nextLine();

                    if (name.isEmpty() || grade.isEmpty()) {
                        System.out.println("❌ Fields cannot be empty!");
                    } else {
                        sms.addStudent(new Student(name, roll, grade));
                        System.out.println("Student added successfully!");
                    }
                    break;

                case 2:
                    System.out.print("Enter Roll No to remove: ");
                    sms.removeStudent(sc.nextInt());
                    break;

                case 3:
                    System.out.print("Enter Roll No to search: ");
                    sms.searchStudent(sc.nextInt());
                    break;

                case 4:
                    sms.displayAll();
                    break;

                case 5:
                    System.out.print("Enter Roll No to edit: ");
                    int r = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter new name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter new grade: ");
                    String newGrade = sc.nextLine();

                    sms.editStudent(r, newName, newGrade);
                    break;

                case 6:
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}