
import java.util.ArrayList;

public class ResultHistory extends BaseFeature {

    @Override
    public void run() {

        message("\n===== RESULT HISTORY & LEADERBOARD =====");

        // Load Registered Students
        ArrayList<Student> students =
                StudentRegistration.loadStudents();

        if (students.isEmpty()) {
            message("No Student Records Found!");
            return;
        }

        int obtainedMarks = 40;
        int totalMarks = 50;

        int percentage =
                (obtainedMarks * 100) / totalMarks;

        message("\n===== STUDENT RESULT HISTORY =====");

        int rank = 1;

        for (Student s : students) {

            message("\nRank: " + rank);
            message("Student Name: " + s.name);
            message("Student Gmail: " + s.email);
            message("Obtained Marks: " +
                    obtainedMarks + "/" + totalMarks);
            message("Percentage: " + percentage + "%");

            if (obtainedMarks >= 25) {
                message("Status: PASS");
            } else {
                message("Status: FAIL");
            }

            rank++;
        }

        message("\n===== END OF RESULT HISTORY =====");
    }
}

