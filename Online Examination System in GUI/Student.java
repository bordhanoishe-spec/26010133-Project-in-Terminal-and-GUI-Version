
package onlineexam;

import javax.swing.*;

public class Student extends Main {

    public void showStudent() {

        JFrame frame = new JFrame("Student Profile");

        JLabel title = new JLabel("Student Profile");
        title.setBounds(120, 20, 200, 30);

        JLabel name = new JLabel("Name:");
        name.setBounds(50, 80, 100, 30);

        JTextField nameField = new JTextField();
        nameField.setBounds(150, 80, 180, 30);

        JLabel email = new JLabel("Email:");
        email.setBounds(50, 130, 100, 30);

        JTextField emailField = new JTextField();
        emailField.setBounds(150, 130, 180, 30);

        JLabel phone = new JLabel("Phone:");
        phone.setBounds(50, 180, 100, 30);

        JTextField phoneField = new JTextField();
        phoneField.setBounds(150, 180, 180, 30);

        JButton save = new JButton("Save");
        save.setBounds(130, 240, 100, 35);

        save.addActionListener(e -> {

            if (nameField.getText().isEmpty()
                || emailField.getText().isEmpty()
                || phoneField.getText().isEmpty()) {

                showMessage("Please fill all fields!");

            } else {
                showMessage("Student Information Saved!");
            }
        });

        frame.add(title);
        frame.add(name);
        frame.add(nameField);
        frame.add(email);
        frame.add(emailField);
        frame.add(phone);
        frame.add(phoneField);
        frame.add(save);

        frame.setSize(400, 350);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
    }
}
