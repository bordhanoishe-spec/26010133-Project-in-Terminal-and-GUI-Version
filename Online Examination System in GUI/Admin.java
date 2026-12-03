
package onlineexam;

import javax.swing.*;

public class Admin extends Main {

    public void showAdmin() {

        JFrame frame = new JFrame("Admin Panel");

        JLabel title = new JLabel("Admin Panel");
        title.setBounds(140, 20, 200, 30);

        JLabel name = new JLabel("Admin Name:");
        name.setBounds(40, 80, 100, 30);

        JTextField nameField = new JTextField();
        nameField.setBounds(150, 80, 180, 30);

        JLabel email = new JLabel("Admin Email:");
        email.setBounds(40, 130, 100, 30);

        JTextField emailField = new JTextField();
        emailField.setBounds(150, 130, 180, 30);

        JButton save = new JButton("Save");
        save.setBounds(130, 190, 100, 35);

        save.addActionListener(e -> {

            if (nameField.getText().isEmpty()
                || emailField.getText().isEmpty()) {

                showMessage("Please fill all fields!");

            } else {
                showMessage("Admin Information Saved!");
            }
        });

        frame.add(title);
        frame.add(name);
        frame.add(nameField);
        frame.add(email);
        frame.add(emailField);
        frame.add(save);

        frame.setSize(400, 300);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
    }
}
