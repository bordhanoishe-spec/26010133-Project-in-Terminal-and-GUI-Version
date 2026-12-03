
import java.util.Scanner;

public class OnlineExaminationSystem extends BaseFeature {

    Scanner sc = new Scanner(System.in);

    StudentRegistration registration = new StudentRegistration();
    StudentProfile profile = new StudentProfile();
    ExamManagement exam = new ExamManagement();
    QuestionManagement question = new QuestionManagement();
    SubjectCategory subject = new SubjectCategory();
    ExamTimer timer = new ExamTimer();
    QuestionNavigation navigation = new QuestionNavigation();
    MarkCalculation marks = new MarkCalculation();
    ResultGeneration result = new ResultGeneration();
    AnswerReview review = new AnswerReview();
    ResultHistory history = new ResultHistory();
    AdminPanel admin = new AdminPanel();
@Override
public void run() {
    start();
}
    public void start() {

        message("Online Examination System");

        while (true) {

            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Student Registration");
            System.out.println("2. Student Profile");
            System.out.println("3. Exam Management");
            System.out.println("4. Question Management");
            System.out.println("5. Subject and Category");
            System.out.println("6. Exam Timer");
            System.out.println("7. Question Navigation");
            System.out.println("8. Mark Calculation");
            System.out.println("9. Result Generation");
            System.out.println("10. Answer Review");
            System.out.println("11. Result History");
            System.out.println("12. Admin Panel");
            System.out.println("0. Exit");

            System.out.print("Enter Choice: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1: registration.run(); 
                break;
                case 2: profile.run(); 
                break;
                case 3: exam.run();
                 break;
                case 4: question.run();
                 break;
                case 5: subject.run(); 
                break;
                case 6: timer.run();
                 break;
                case 7: navigation.run(); 
                break;
                case 8: marks.run();
                 break;
                case 9: result.run();
                 break;
                case 10: review.run();
                 break;
                case 11: history.run();
                
                break;
                case 12: admin.run(); 
                break;

                case 0:
                    System.out.println("Thank You!");
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
