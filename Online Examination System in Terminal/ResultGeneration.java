
import java.util.Scanner;
import java.util.ArrayList;

public class ResultGeneration extends BaseFeature {

    Scanner sc = new Scanner(System.in);

    @Override
    public void run() {

        message("\n===== RESULT GENERATION =====");

        System.out.print("Enter Student Name: ");
        String studentName = sc.nextLine().trim();

        if (studentName.isEmpty()) {
            message("Student Name Cannot Be Empty!");
            return;
        }

        // Load Registered Students
        ArrayList<Student> students =
                StudentRegistration.loadStudents();

        boolean found = false;

        // Search Student By Name
        for (Student s : students) {

            if (s.name != null &&
                s.name.equalsIgnoreCase(studentName)) {

                found = true;

                // Current Mark Calculation
                int correct = 8;
                int marksPerQuestion = 5;
                int totalMarks = correct * marksPerQuestion;

                int fullMarks = 50;

                message("\n===== STUDENT RESULT =====");
                message("Student Name: " + s.name);
                message("Student Gmail: " + s.email);
                message("Obtained Marks: " + totalMarks);
                message("Total Marks: " + fullMarks);

                if (totalMarks >= 25) {
                    message("Status: PASS");
                } else {
                    message("Status: FAIL");
                }

                break;
            }
        }

        if (!found) {
            message("\nStudent Not Found!");
            message("Please Check Student Name.");
        }
    }
}
