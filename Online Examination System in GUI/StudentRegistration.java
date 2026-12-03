
package onlineexam;

import javax.swing.*;

public class StudentRegistration extends Main {

    public void showRegistration() {

        JFrame frame = new JFrame("Student Registration");

        JLabel title = new JLabel("STUDENT REGISTRATION");
        title.setBounds(100, 20, 250, 30);

        JLabel name = new JLabel("Student Name:");
        name.setBounds(40, 80, 110, 30);

        JTextField nameField = new JTextField();
        nameField.setBounds(160, 80, 180, 30);

        JLabel email = new JLabel("Email:");
        email.setBounds(40, 130, 110, 30);

        JTextField emailField = new JTextField();
        emailField.setBounds(160, 130, 180, 30);

        JLabel phone = new JLabel("Phone:");
        phone.setBounds(40, 180, 110, 30);

        JTextField phoneField = new JTextField();
        phoneField.setBounds(160, 180, 180, 30);

        JLabel password = new JLabel("Password:");
        password.setBounds(40, 230, 110, 30);

        JPasswordField passwordField = new JPasswordField();
        passwordField.setBounds(160, 230, 180, 30);

        JButton register = new JButton("Register");
        register.setBounds(130, 290, 120, 35);

        register.addActionListener(e -> {

            String studentName = nameField.getText();
            String studentEmail = emailField.getText();
            String studentPhone = phoneField.getText();
            String studentPassword =
                new String(passwordField.getPassword());

            if (studentName.isEmpty()
                || studentEmail.isEmpty()
                || studentPhone.isEmpty()
                || studentPassword.isEmpty()) {

                showMessage("Please fill all fields!");

            } else {

                showMessage("Student Registration Successful!");

                nameField.setText("");
                emailField.setText("");
                phoneField.setText("");
                passwordField.setText("");
            }
        });

        frame.add(title);
        frame.add(name);
        frame.add(nameField);
        frame.add(email);
        frame.add(emailField);
        frame.add(phone);
        frame.add(phoneField);
        frame.add(password);
        frame.add(passwordField);
        frame.add(register);

        frame.setSize(400, 400);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
    }
}
