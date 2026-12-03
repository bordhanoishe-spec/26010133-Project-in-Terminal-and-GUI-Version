
package onlineexam;

import javax.swing.*;

public class MarkCalculation extends Main {

    public void showCalculation() {

        JFrame frame = new JFrame("Mark Calculation");

        JLabel title = new JLabel("MARK CALCULATION");
        title.setBounds(110, 20, 250, 30);

        JLabel total = new JLabel("Total Questions:");
        total.setBounds(40, 80, 120, 30);

        JTextField totalField = new JTextField();
        totalField.setBounds(170, 80, 150, 30);

        JLabel correct = new JLabel("Correct Answers:");
        correct.setBounds(40, 130, 120, 30);

        JTextField correctField = new JTextField();
        correctField.setBounds(170, 130, 150, 30);

        JLabel mark = new JLabel("Mark Per Question:");
        mark.setBounds(40, 180, 130, 30);

        JTextField markField = new JTextField();
        markField.setBounds(170, 180, 150, 30);

        JButton calculate = new JButton("Calculate Marks");
        calculate.setBounds(110, 240, 160, 35);

        calculate.addActionListener(e -> {

            try {

                int totalQuestions =
                    Integer.parseInt(totalField.getText());

                int correctAnswers =
                    Integer.parseInt(correctField.getText());

                double markPerQuestion =
                    Double.parseDouble(markField.getText());

                if (totalQuestions <= 0
                    || correctAnswers < 0
                    || correctAnswers > totalQuestions
                    || markPerQuestion < 0) {

                    showMessage("Please enter valid values!");

                } else {

                    int wrongAnswers =
                        totalQuestions - correctAnswers;

                    double obtainedMarks =
                        correctAnswers * markPerQuestion;

                    showMessage(
                        "Total Questions: " + totalQuestions
                        + "\nCorrect Answers: " + correctAnswers
                        + "\nWrong Answers: " + wrongAnswers
                        + "\nObtained Marks: " + obtainedMarks
                    );
                }

            } catch (NumberFormatException ex) {

                showMessage("Please enter numbers only!");
            }
        });

        frame.add(title);
        frame.add(total);
        frame.add(totalField);
        frame.add(correct);
        frame.add(correctField);
        frame.add(mark);
        frame.add(markField);
        frame.add(calculate);

        frame.setSize(400, 350);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
    }
}
