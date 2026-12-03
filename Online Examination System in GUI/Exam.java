
package onlineexam;

import javax.swing.*;

public class Exam extends Main {

    public void showExam() {

        JFrame frame = new JFrame("Exam Management");

        JLabel title = new JLabel("Exam Management");
        title.setBounds(120, 20, 200, 30);

        JLabel name = new JLabel("Exam Name:");
        name.setBounds(40, 80, 100, 30);

        JTextField nameField = new JTextField();
        nameField.setBounds(150, 80, 180, 30);

        JLabel subject = new JLabel("Subject:");
        subject.setBounds(40, 130, 100, 30);

        JTextField subjectField = new JTextField();
        subjectField.setBounds(150, 130, 180, 30);

        JLabel duration = new JLabel("Duration:");
        duration.setBounds(40, 180, 100, 30);

        JTextField durationField = new JTextField();
        durationField.setBounds(150, 180, 180, 30);

        JButton save = new JButton("Save");
        save.setBounds(130, 240, 100, 35);

        save.addActionListener(e -> {

            if (nameField.getText().isEmpty()
                || subjectField.getText().isEmpty()
                || durationField.getText().isEmpty()) {

                showMessage("Please fill all fields!");

            } else {
                showMessage("Exam Saved Successfully!");
            }
        });

        frame.add(title);
        frame.add(name);
        frame.add(nameField);
        frame.add(subject);
        frame.add(subjectField);
        frame.add(duration);
        frame.add(durationField);
        frame.add(save);

        frame.setSize(400, 350);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
    }
}
