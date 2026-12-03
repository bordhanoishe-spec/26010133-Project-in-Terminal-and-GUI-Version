
package onlineexam;

import javax.swing.*;

public class SubjectCategory extends Main {

    public void showCategory() {

        JFrame frame = new JFrame("Subject Category");

        JLabel title = new JLabel("SUBJECT CATEGORY");
        title.setBounds(110, 20, 250, 30);

        JLabel name = new JLabel("Category Name:");
        name.setBounds(40, 80, 110, 30);

        JTextField nameField = new JTextField();
        nameField.setBounds(160, 80, 180, 30);

        JLabel description = new JLabel("Description:");
        description.setBounds(40, 130, 110, 30);

        JTextField descriptionField = new JTextField();
        descriptionField.setBounds(160, 130, 180, 30);

        JButton add = new JButton("Add Category");
        add.setBounds(120, 190, 140, 35);

        JTextArea categoryList = new JTextArea();
        categoryList.setEditable(false);

        JScrollPane scroll = new JScrollPane(categoryList);
        scroll.setBounds(40, 250, 300, 120);

        add.addActionListener(e -> {

            String categoryName = nameField.getText();
            String categoryDescription = descriptionField.getText();

            if (categoryName.isEmpty()
                || categoryDescription.isEmpty()) {

                showMessage("Please fill all fields!");

            } else {

                categoryList.append(
                    "Category: " + categoryName
                    + "\nDescription: " + categoryDescription
                    + "\n-------------------------\n"
                );

                showMessage("Category Added Successfully!");

                nameField.setText("");
                descriptionField.setText("");
            }
        });

        frame.add(title);
        frame.add(name);
        frame.add(nameField);
        frame.add(description);
        frame.add(descriptionField);
        frame.add(add);
        frame.add(scroll);

        frame.setSize(400, 450);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
    }
}
