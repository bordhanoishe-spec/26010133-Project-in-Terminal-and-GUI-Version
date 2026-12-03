import java.util.ArrayList;
import java.util.Scanner;

public class StudentProfile extends BaseFeature {

    @Override
    public void run() {
        try (Scanner sc = new Scanner(System.in)) {
        System.out.println("\n===== STUDENT PROFILE =====");

        ArrayList<Student> students =
            StudentRegistration.loadStudents();

        if (students.isEmpty()) {

            System.out.println("No Student Registered Yet!");
            return;
        }

        for (Student s : students) {
            if (s != null && s.email != null) {

            System.out.println("----------------------");

            s.display();
        }
    }
        System.out.println("\n0. Back to Main Menu");
        System.out.println("Press 0 to Continue...");

        while (!sc.nextLine().equals("0")) {
            System.out.println("Please Enter 0 to Go Back:");
        
    }
        }
}
}
