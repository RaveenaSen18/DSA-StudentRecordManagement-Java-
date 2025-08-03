import java.util.*;
import java.io.*;

public class StudentRecordSystem {
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void addStudent() {
        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();
        sc.nextLine();

        for (Student s : students) {
            if (s.roll == roll) {
                System.out.println("❌ Roll number already exists!");
                return;
            }
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Department: ");
        String dept = sc.nextLine();
        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        Student s = new Student(roll, name, dept, marks);
        students.add(s);
        System.out.println("✅ Student added successfully!");
    }

    public static void displayAll() {
        if (students.isEmpty()) {
            System.out.println("⚠️ No student records found.");
            return;
        }

        for (Student s : students) {
            s.display();
        }
    }

    public static void searchStudent() {
        System.out.print("Enter Roll Number to search: ");
        int roll = sc.nextInt();
        for (Student s : students) {
            if (s.roll == roll) {
                System.out.println("✅ Student Found:");
                s.display();
                return;
            }
        }
        System.out.println("❌ Student not found.");
    }

    public static void deleteStudent() {
        System.out.print("Enter Roll Number to delete: ");
        int roll = sc.nextInt();
        Iterator<Student> it = students.iterator();
        while (it.hasNext()) {
            Student s = it.next();
            if (s.roll == roll) {
                it.remove();
                System.out.println("🗑️ Student deleted.");
                return;
            }
        }
        System.out.println("❌ Student not found.");
    }

    public static void sortStudents() {
        System.out.print("Sort by (1 - Name, 2 - Marks): ");
        int choice = sc.nextInt();
        if (choice == 1) {
            students.sort(Comparator.comparing(s -> s.name));
            System.out.println("✅ Sorted by name.");
        } else if (choice == 2) {
            students.sort(Comparator.comparingDouble(s -> s.marks));
            System.out.println("✅ Sorted by marks.");
        } else {
            System.out.println("❌ Invalid choice.");
        }
    }

    public static void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("students.dat"))) {
            oos.writeObject(students);
            System.out.println("✅ Records saved to file.");
        } catch (IOException e) {
            System.out.println("❌ Error saving file: " + e.getMessage());
        }
    }

    public static void loadFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("students.dat"))) {
            students = (ArrayList<Student>) ois.readObject();
            System.out.println("✅ Records loaded from file.");
        } catch (Exception e) {
            System.out.println("⚠️ No saved file found or file is corrupted.");
        }
    }

    public static void main(String[] args) {
        loadFromFile();
        while (true) {
            System.out.println("\n====== Student Record Menu ======");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Sort Students");
            System.out.println("6. Save Records to File");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            int option = sc.nextInt();
            switch (option) {
                case 1: addStudent(); break;
                case 2: displayAll(); break;
                case 3: searchStudent(); break;
                case 4: deleteStudent(); break;
                case 5: sortStudents(); break;
                case 6: saveToFile(); break;
                case 7: System.out.println("👋 Exiting. Thank you!"); return;
                default: System.out.println("❌ Invalid choice.");
            }
        }
    }
}