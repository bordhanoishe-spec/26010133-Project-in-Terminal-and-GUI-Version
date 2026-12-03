
package onlineexam;

import javax.swing.*;

public class AnswerReview extends Main {

    public void showReview() {

        JFrame frame = new JFrame("Answer Review");

        JLabel title = new JLabel("Answer Review");
        title.setBounds(120, 20, 200, 30);

        JLabel question = new JLabel("Question:");
        question.setBounds(40, 80, 100, 30);

        JTextField questionField = new JTextField();
        questionField.setBounds(150, 80, 180, 30);

        JLabel yourAnswer = new JLabel("Your Answer:");
        yourAnswer.setBounds(40, 130, 100, 30);

        JTextField answerField = new JTextField();
        answerField.setBounds(150, 130, 180, 30);

        JLabel correctAnswer = new JLabel("Correct Answer:");
        correctAnswer.setBounds(40, 180, 110, 30);

        JTextField correctField = new JTextField();
        correctField.setBounds(150, 180, 180, 30);

        JButton check = new JButton("Check Answer");
        check.setBounds(120, 240, 140, 35);

        check.addActionListener(e -> {

            String answer = answerField.getText();
            String correct = correctField.getText();

            if (questionField.getText().isEmpty()
                || answer.isEmpty() || correct.isEmpty()) {

                showMessage("Please fill all fields!");

            } else if (answer.equalsIgnoreCase(correct)) {

                showMessage("Your Answer is Correct!");

            } else {

                showMessage("Your Answer is Wrong!");
            }
        });

        frame.add(title);
        frame.add(question);
        frame.add(questionField);
        frame.add(yourAnswer);
        frame.add(answerField);
        frame.add(correctAnswer);
        frame.add(correctField);
        frame.add(check);

        frame.setSize(400, 350);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
    }
}
