
package onlineexam;

import javax.swing.*;
import java.awt.*;

public class Dashboard extends Main {

    public void showDashboard() {

        JFrame frame = new JFrame("Online Examination System");

        // Main Layout
        frame.setLayout(new BorderLayout(10, 10));

        // Title
        JLabel title = new JLabel(
            "ONLINE EXAMINATION SYSTEM",
            JLabel.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBorder(BorderFactory.createEmptyBorder(
            20, 10, 15, 10
        ));

        // Feature Panel
        JPanel panel = new JPanel();

        panel.setLayout(new GridLayout(0, 2, 15, 15));

        panel.setBorder(BorderFactory.createEmptyBorder(
            15, 15, 15, 15
        ));

        // Buttons
        JButton student = new JButton("Student Profile");
        JButton exam = new JButton("Exam Management");
        JButton question = new JButton("Question Management");
        JButton subject = new JButton("Subject Management");
        JButton result = new JButton("View Result");
        JButton admin = new JButton("Admin Panel");
        JButton timer = new JButton("Exam Timer");
        JButton review = new JButton("Answer Review");
        JButton leaderboard = new JButton("Leaderboard");
        JButton registration = new JButton("Student Registration");
        JButton category = new JButton("Subject Category");
        JButton navigation = new JButton("Question Navigation");
        JButton calculation = new JButton("Mark Calculation");
        JButton generation = new JButton("Result Generation");
        JButton history = new JButton("Result History");

        // Add buttons to panel
        JButton[] buttons = {
            student, exam,
            question, subject,
            result, admin,
            timer, review,
            leaderboard, registration,
            category, navigation,
            calculation, generation,
            history
        };

        for (JButton button : buttons) {

            button.setFont(new Font("Arial", Font.BOLD, 14));

            button.setPreferredSize(
                new Dimension(220, 65)
            );

            panel.add(button);
        }

        // Student Profile
        student.addActionListener(e -> {
            new Student().showStudent();
        });

        // Exam Management
        exam.addActionListener(e -> {
            new Exam().showExam();
        });

        // Question Management
        question.addActionListener(e -> {
            new Question().showQuestion();
        });

        // Subject Management
        subject.addActionListener(e -> {
            new Subject().showSubject();
        });

        // View Result
        result.addActionListener(e -> {
            new Result().showResult();
        });

        // Admin Panel
        admin.addActionListener(e -> {
            new Admin().showAdmin();
        });

        // Exam Timer
        timer.addActionListener(e -> {
            new Timer().showTimer();
        });

        // Answer Review
        review.addActionListener(e -> {
            new AnswerReview().showReview();
        });

        // Leaderboard
        leaderboard.addActionListener(e -> {
            new Leaderboard().showLeaderboard();
        });

        // Student Registration
        registration.addActionListener(e -> {
            new StudentRegistration().showRegistration();
        });

        // Subject Category
        category.addActionListener(e -> {
            new SubjectCategory().showCategory();
        });

        // Question Navigation
        navigation.addActionListener(e -> {
            new QuestionNavigation().showNavigation();
        });

        // Mark Calculation
        calculation.addActionListener(e -> {
            new MarkCalculation().showCalculation();
        });

        // Result Generation
        generation.addActionListener(e -> {
            new ResultGeneration().showGeneration();
        });

        // Result History
        history.addActionListener(e -> {
            new ResultHistory().showHistory();
        });

        // Scroll Pane
        JScrollPane scroll = new JScrollPane(panel);

        // Logout Button
        JButton logout = new JButton("Logout");

        logout.setFont(new Font("Arial", Font.BOLD, 14));

        logout.addActionListener(e -> {

            int choice = JOptionPane.showConfirmDialog(
                frame,
                "Are you sure you want to Logout?",
                "Logout",
                JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {

                frame.dispose();

                new Login().showLogin();
            }
        });

        // Add Components
        frame.add(title, BorderLayout.NORTH);
        frame.add(scroll, BorderLayout.CENTER);
        frame.add(logout, BorderLayout.SOUTH);

        // Frame Settings
        frame.setSize(700, 700);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
