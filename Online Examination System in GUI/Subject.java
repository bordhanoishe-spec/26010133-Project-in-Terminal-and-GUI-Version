
package onlineexam;

import javax.swing.*;

public class Subject extends Main {

    public void showSubject() {

        JFrame frame = new JFrame("Subject Management");

        JLabel title = new JLabel("Subject Management");
        title.setBounds(110, 20, 200, 30);

        JLabel name = new JLabel("Subject Name:");
        name.setBounds(40, 80, 100, 30);

        JTextField nameField = new JTextField();
        nameField.setBounds(150, 80, 180, 30);

        JButton save = new JButton("Save");
        save.setBounds(130, 140, 100, 35);

        save.addActionListener(e -> {

            if (nameField.getText().isEmpty()) {

                showMessage("Please enter subject name!");

            } else {
                showMessage("Subject Saved Successfully!");
            }
        });

        frame.add(title);
        frame.add(name);
        frame.add(nameField);
        frame.add(save);

        frame.setSize(400, 250);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
    }
}
