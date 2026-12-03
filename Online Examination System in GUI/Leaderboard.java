
package onlineexam;

import javax.swing.*;

public class Leaderboard extends Main {

    public void showLeaderboard() {

        JFrame frame = new JFrame("Student Leaderboard");

        JLabel title = new JLabel("STUDENT LEADERBOARD");
        title.setBounds(100, 20, 250, 30);

        JLabel name = new JLabel("Student Name:");
        name.setBounds(40, 80, 120, 30);

        JTextField nameField = new JTextField();
        nameField.setBounds(160, 80, 180, 30);

        JLabel marks = new JLabel("Total Marks:");
        marks.setBounds(40, 130, 120, 30);

        JTextField marksField = new JTextField();
        marksField.setBounds(160, 130, 180, 30);

        JButton add = new JButton("Add Student");
        add.setBounds(120, 190, 140, 35);

        JTextArea result = new JTextArea();
        result.setBounds(40, 250, 300, 120);
        result.setEditable(false);

        add.addActionListener(e -> {

            String studentName = nameField.getText();
            String studentMarks = marksField.getText();

            if (studentName.isEmpty() || studentMarks.isEmpty()) {

                showMessage("Please fill all fields!");

            } else {

                result.append(
                    "Name: " + studentName
                    + " | Marks: " + studentMarks + "\n"
                );

                nameField.setText("");
                marksField.setText("");
            }
        });

        frame.add(title);
        frame.add(name);
        frame.add(nameField);
        frame.add(marks);
        frame.add(marksField);
        frame.add(add);
        frame.add(result);

        frame.setSize(400, 450);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
    }
}
