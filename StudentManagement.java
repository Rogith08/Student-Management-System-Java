import java.io.*;
import java.util.*;

public class StudentManagement {


static final String FILE_NAME = "students.txt";
static Scanner sc = new Scanner(System.in);

public static void main(String[] args) {

    if (!login()) {
        System.out.println("Invalid Login!");
        return;
    }

    while (true) {

        System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
        System.out.println("1. Add Student");
        System.out.println("2. View Students");
        System.out.println("3. Search Student");
        System.out.println("4. Delete Student");
        System.out.println("5. Update Student");
        System.out.println("6. Total Students");
        System.out.println("7. Exit");

        System.out.print("Enter Choice: ");

        int choice;

        try {
            choice = sc.nextInt();
            sc.nextLine();
        } catch (Exception e) {
            System.out.println("Please enter a valid number.");
            sc.nextLine();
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
                deleteStudent();
                break;

            case 5:
                updateStudent();
                break;

            case 6:
                totalStudents();
                break;

            case 7:
                System.out.println("Thank You!");
                System.exit(0);

            default:
                System.out.println("Invalid Choice");
        }
    }
}

static boolean login() {

    System.out.println("===== LOGIN =====");

    System.out.print("Username: ");
    String username = sc.nextLine();

    System.out.print("Password: ");
    String password = sc.nextLine();

    return username.equals("admin")
            && password.equals("admin123");
}

static void addStudent() {

    try {

        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        List<Student> students = loadStudents();

        for (Student s : students) {

            if (s.getId() == id) {

                System.out.println("Student ID already exists!");
                return;
            }
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        Student student =
                new Student(id, name, dept);

        BufferedWriter bw =
                new BufferedWriter(
                        new FileWriter(FILE_NAME, true));

        bw.write(student.toString());
        bw.newLine();
        bw.close();

        System.out.println("Student Added Successfully");

    } catch (Exception e) {

        System.out.println("Invalid Input");
        sc.nextLine();
    }
}

static List<Student> loadStudents() {

    List<Student> students = new ArrayList<>();

    try {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return students;
        }

        BufferedReader br =
                new BufferedReader(
                        new FileReader(FILE_NAME));

        String line;

        while ((line = br.readLine()) != null) {

            students.add(
                    Student.fromString(line));
        }

        br.close();

    } catch (Exception e) {

        System.out.println("Error Loading Data");
    }

    return students;
}

static void viewStudents() {

    List<Student> students = loadStudents();

    if (students.isEmpty()) {

        System.out.println("No Records Found");
        return;
    }

    for (Student s : students) {

        s.display();
    }
}

static void searchStudent() {

    try {

        System.out.print("Enter Student ID: ");
        int searchId = sc.nextInt();

        List<Student> students =
                loadStudents();

        boolean found = false;

        for (Student s : students) {

            if (s.getId() == searchId) {

                s.display();
                found = true;
                break;
            }
        }

        if (!found) {

            System.out.println("Student Not Found");
        }

    } catch (Exception e) {

        System.out.println("Invalid Input");
        sc.nextLine();
    }
}

static void deleteStudent() {

    try {

        System.out.print(
                "Enter Student ID to Delete: ");

        int deleteId = sc.nextInt();

        List<Student> students =
                loadStudents();

        boolean removed =
                students.removeIf(
                        s -> s.getId() == deleteId);

        if (!removed) {

            System.out.println(
                    "Student Not Found");
            return;
        }

        BufferedWriter bw =
                new BufferedWriter(
                        new FileWriter(FILE_NAME));

        for (Student s : students) {

            bw.write(s.toString());
            bw.newLine();
        }

        bw.close();

        System.out.println(
                "Student Deleted Successfully");

    } catch (Exception e) {

        System.out.println("Invalid Input");
        sc.nextLine();
    }
}

static void updateStudent() {

    try {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        List<Student> students =
                loadStudents();

        boolean found = false;

        for (int i = 0;
             i < students.size();
             i++) {

            if (students.get(i)
                    .getId() == id) {

                System.out.print(
                        "Enter New Name: ");

                String newName =
                        sc.nextLine();

                System.out.print(
                        "Enter New Department: ");

                String newDept =
                        sc.nextLine();

                students.set(
                        i,
                        new Student(
                                id,
                                newName,
                                newDept));

                found = true;
                break;
            }
        }

        if (!found) {

            System.out.println(
                    "Student Not Found");
            return;
        }

        BufferedWriter bw =
                new BufferedWriter(
                        new FileWriter(FILE_NAME));

        for (Student s : students) {

            bw.write(s.toString());
            bw.newLine();
        }

        bw.close();

        System.out.println(
                "Student Updated Successfully");

    } catch (Exception e) {

        System.out.println("Invalid Input");
        sc.nextLine();
    }
}

static void totalStudents() {

    List<Student> students =
            loadStudents();

    System.out.println(
            "Total Students: "
                    + students.size());
}


}
