
package onlineexam;

import javax.swing.*;

public class QuestionNavigation extends Main {

    public void showNavigation() {

        JFrame frame = new JFrame("Question Navigation");

        JLabel title = new JLabel("QUESTION NAVIGATION");
        title.setBounds(100, 20, 250, 30);

        JLabel number = new JLabel("Question 1 of 5");
        number.setBounds(140, 80, 150, 30);

        JTextArea question = new JTextArea();
        question.setBounds(40, 130, 300, 100);
        question.setLineWrap(true);
        question.setWrapStyleWord(true);
        question.setEditable(false);

        String[] questions = {
            "What is Java?",
            "What is a Class in Java?",
            "What is an Object?",
            "What is Inheritance?",
            "What is a Constructor?"
        };

        final int[] current = {0};

        question.setText(questions[current[0]]);

        JButton previous = new JButton("Previous");
        previous.setBounds(50, 270, 120, 35);

        JButton next = new JButton("Next");
        next.setBounds(210, 270, 120, 35);

        previous.setEnabled(false);

        previous.addActionListener(e -> {

            if (current[0] > 0) {

                current[0]--;

                question.setText(questions[current[0]]);

                number.setText(
                    "Question " + (current[0] + 1) + " of 5"
                );

                next.setEnabled(true);

                if (current[0] == 0) {
                    previous.setEnabled(false);
                }
            }
        });

        next.addActionListener(e -> {

            if (current[0] < questions.length - 1) {

                current[0]++;

                question.setText(questions[current[0]]);

                number.setText(
                    "Question " + (current[0] + 1) + " of 5"
                );

                previous.setEnabled(true);

                if (current[0] == questions.length - 1) {
                    next.setEnabled(false);
                }
            }
        });

        frame.add(title);
        frame.add(number);
        frame.add(question);
        frame.add(previous);
        frame.add(next);

        frame.setSize(400, 380);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
    }
}
