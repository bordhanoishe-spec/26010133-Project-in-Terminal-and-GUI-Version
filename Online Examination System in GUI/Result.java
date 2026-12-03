
package onlineexam;

import javax.swing.*;

public class Result extends Main {

    public void showResult() {

        JFrame frame = new JFrame("Student Result");

        JLabel title = new JLabel("Student Result");
        title.setBounds(130, 20, 200, 30);

        JLabel name = new JLabel("Student Name:");
        name.setBounds(40, 80, 100, 30);

        JTextField nameField = new JTextField();
        nameField.setBounds(150, 80, 180, 30);

        JLabel exam = new JLabel("Exam Name:");
        exam.setBounds(40, 130, 100, 30);

        JTextField examField = new JTextField();
        examField.setBounds(150, 130, 180, 30);

        JLabel marks = new JLabel("Marks:");
        marks.setBounds(40, 180, 100, 30);

        JTextField marksField = new JTextField();
        marksField.setBounds(150, 180, 180, 30);

        JButton show = new JButton("Show Result");
        show.setBounds(120, 240, 130, 35);

        show.addActionListener(e -> {

            if (nameField.getText().isEmpty()
                || examField.getText().isEmpty()
                || marksField.getText().isEmpty()) {

                showMessage("Please fill all fields!");

            } else {

                showMessage(
                    "Student: " + nameField.getText()
                    + "\nExam: " + examField.getText()
                    + "\nMarks: " + marksField.getText()
                );
            }
        });

        frame.add(title);
        frame.add(name);
        frame.add(nameField);
        frame.add(exam);
        frame.add(examField);
        frame.add(marks);
        frame.add(marksField);
        frame.add(show);

        frame.setSize(400, 350);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
    }
}
