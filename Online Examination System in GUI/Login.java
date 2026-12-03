
package onlineexam;

import javax.swing.*;

public class Login extends Main {

    public void showLogin() {

        JFrame frame = new JFrame("Student Login");

        JLabel title = new JLabel("Student Login");
        title.setBounds(130, 30, 200, 30);

        JLabel email = new JLabel("Email:");
        email.setBounds(50, 90, 100, 30);

        JTextField emailField = new JTextField();
        emailField.setBounds(150, 90, 180, 30);

        JLabel password = new JLabel("Password:");
        password.setBounds(50, 140, 100, 30);

        JPasswordField passwordField = new JPasswordField();
        passwordField.setBounds(150, 140, 180, 30);

        JButton login = new JButton("Login");
        login.setBounds(150, 200, 100, 35);

        login.addActionListener(e -> {

            String userEmail = emailField.getText();
            String userPassword =
                new String(passwordField.getPassword());

            if (!userEmail.isEmpty() && !userPassword.isEmpty()) {

                showMessage("Login Successful!");

                frame.dispose();

                Dashboard d = new Dashboard();
                d.showDashboard();

            } else {
                showMessage("Please enter Email and Password!");
            }
        });

        frame.add(title);
        frame.add(email);
        frame.add(emailField);
        frame.add(password);
        frame.add(passwordField);
        frame.add(login);

        frame.setSize(400, 320);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
