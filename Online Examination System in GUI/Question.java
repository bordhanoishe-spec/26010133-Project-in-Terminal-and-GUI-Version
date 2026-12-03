
package onlineexam;

import javax.swing.*;

public class Question extends Main {

    public void showQuestion() {

        JFrame frame = new JFrame("Question Management");

        JLabel title = new JLabel("Add Question");
        title.setBounds(120, 20, 200, 30);

        JLabel question = new JLabel("Question:");
        question.setBounds(30, 70, 100, 30);

        JTextField questionField = new JTextField();
        questionField.setBounds(130, 70, 200, 30);

        JLabel optionA = new JLabel("Option A:");
        optionA.setBounds(30, 120, 100, 30);

        JTextField aField = new JTextField();
        aField.setBounds(130, 120, 200, 30);

        JLabel optionB = new JLabel("Option B:");
        optionB.setBounds(30, 160, 100, 30);

        JTextField bField = new JTextField();
        bField.setBounds(130, 160, 200, 30);

        JButton save = new JButton("Save");
        save.setBounds(130, 220, 100, 35);

        save.addActionListener(e -> {

            if (questionField.getText().isEmpty()
                || aField.getText().isEmpty()
                || bField.getText().isEmpty()) {

                showMessage("Please fill all fields!");

            } else {
                showMessage("Question Saved Successfully!");
            }
        });

        frame.add(title);
        frame.add(question);
        frame.add(questionField);
        frame.add(optionA);
        frame.add(aField);
        frame.add(optionB);
        frame.add(bField);
        frame.add(save);

        frame.setSize(400, 320);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
    }
}
