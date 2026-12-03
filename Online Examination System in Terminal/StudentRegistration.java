
import java.util.Scanner;
import java.io.*;
import java.util.ArrayList;

public class StudentRegistration extends BaseFeature {

    Scanner sc = new Scanner(System.in);

    @Override
    public void run() {

        System.out.println("\n===== STUDENT REGISTRATION =====");
        System.out.println("0. Back to Main Menu");

System.out.print("Enter Your Name (or 0 to Back): ");
String name = sc.nextLine();

if (name.equals("0")) {
    System.out.println("Returning to Main Menu...");
    return;
}

        System.out.print("Enter Your Name: ");
        name = sc.nextLine();

        System.out.print("Enter Your Gmail: ");
        String email = sc.nextLine();

        System.out.print("Enter Your Password: ");
        String password = sc.nextLine();

        if (name.trim().isEmpty() ||
            email.trim().isEmpty() ||
            password.trim().isEmpty()) {

            System.out.println("All Fields Are Required!");
            return;
        }

        ArrayList<Student> students = loadStudents();

        // Check Duplicate Gmail
        for (Student s : students) {

            if (s.email != null &&s.email.equalsIgnoreCase(email)) {

                System.out.println("Gmail Already Registered!");
                System.out.println("Please Use Another Gmail.");
                return;
            }
        }

        // Create Student Object
        Student student = new Student(name, email, password);

        students.add(student);

        // Save Student Data
        saveStudents(students);

        System.out.println("\nRegistration Successful!");
        System.out.println("Your Data Saved Successfully!");

        System.out.println("\nPress Enter to Continue...");
        sc.nextLine();
        return;
    }


    // Save Data Method
    public static void saveStudents(ArrayList<Student> students) {

        File folder = new File("data");

        if (!folder.exists()) {
            folder.mkdirs();
        }

        File file = new File(folder, "student.dat");

        try (ObjectOutputStream out = new ObjectOutputStream(
                new FileOutputStream(file))) {

            out.writeObject(students);

            System.out.println("File Location: " +
                    file.getAbsolutePath());

        } catch (IOException e) {

            System.out.println("Data Saving Error!");
            System.out.println(e.getMessage());
        }
    }


    // Load Data Method
    public static ArrayList<Student> loadStudents() {

        File file = new File("data/student.dat");

        if (!file.exists() || file.length() == 0) {

            return new ArrayList<Student>();
        }

        try (ObjectInputStream in = new ObjectInputStream(
                new FileInputStream(file))) {

            Object obj = in.readObject();

            if (obj instanceof ArrayList<?>) {

                ArrayList<?> list = (ArrayList<?>) obj;

                ArrayList<Student> students = new ArrayList<>();

                for (Object item : list) {

                    if (item instanceof Student) {

                        students.add((Student) item);
                    }
                }

                return students;
            }

        } catch (IOException | ClassNotFoundException e) {

            System.out.println("Data Reading Error: " +
                    e.getMessage());
        }

        return new ArrayList<Student>();
    }
}
