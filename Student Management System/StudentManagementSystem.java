import java.util.*;
import java.io.*;

public class StudentManagementSystem {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();
    static final String FILE_NAME = "students.txt";

    // Student Class
    static class Student {
        int rollNo;
        String name;
        String department;
        double marks;

        Student(int rollNo, String name, String department, double marks) {
            this.rollNo = rollNo;
            this.name = name;
            this.department = department;
            this.marks = marks;
        }

        String getGrade() {
            if (marks >= 90)
                return "A+";
            else if (marks >= 75)
                return "A";
            else if (marks >= 60)
                return "B";
            else if (marks >= 50)
                return "C";
            else
                return "Fail";
        }

        @Override
        public String toString() {
            return "----------------------------------\n" +
                    "Roll No    : " + rollNo + "\n" +
                    "Name       : " + name + "\n" +
                    "Department : " + department + "\n" +
                    "Marks      : " + marks + "\n" +
                    "Grade      : " + getGrade() + "\n" +
                    "----------------------------------";
        }
    }

    public static void main(String[] args) {

        loadStudents();

        while (true) {
            System.out.println("\n====== STUDENT MANAGEMENT SYSTEM ======");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Save & Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    displayStudents();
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
                    saveStudents();
                    System.out.println("Data Saved Successfully.");
                    System.out.println("Thank You!");
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }

    static void addStudent() {
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        students.add(new Student(roll, name, dept, marks));

        System.out.println("Student Added Successfully.");
    }

    static void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No Student Records Found.");
            return;
        }

        for (Student s : students) {
            System.out.println(s);
        }
    }

    static void searchStudent() {

        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();

        for (Student s : students) {
            if (s.rollNo == roll) {
                System.out.println(s);
                return;
            }
        }

        System.out.println("Student Not Found.");
    }

    static void updateStudent() {

        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();
        sc.nextLine();

        for (Student s : students) {

            if (s.rollNo == roll) {

                System.out.print("Enter New Name: ");
                s.name = sc.nextLine();

                System.out.print("Enter New Department: ");
                s.department = sc.nextLine();

                System.out.print("Enter New Marks: ");
                s.marks = sc.nextDouble();

                System.out.println("Student Updated Successfully.");
                return;
            }
        }

        System.out.println("Student Not Found.");
    }

    static void deleteStudent() {

        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();

        Iterator<Student> it = students.iterator();

        while (it.hasNext()) {
            Student s = it.next();

            if (s.rollNo == roll) {
                it.remove();
                System.out.println("Student Deleted Successfully.");
                return;
            }
        }

        System.out.println("Student Not Found.");
    }

    static void saveStudents() {

        try {
            PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME));

            for (Student s : students) {
                pw.println(s.rollNo + "," + s.name + "," + s.department + "," + s.marks);
            }

            pw.close();

        } catch (IOException e) {
            System.out.println("Error Saving File.");
        }
    }

    static void loadStudents() {

        File file = new File(FILE_NAME);

        if (!file.exists())
            return;

        try {
            Scanner fileScanner = new Scanner(file);

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] data = line.split(",");

                students.add(new Student(
                        Integer.parseInt(data[0]),
                        data[1],
                        data[2],
                        Double.parseDouble(data[3])));
            }

            fileScanner.close();

        } catch (Exception e) {
            System.out.println("Error Loading File.");
        }
    }
}