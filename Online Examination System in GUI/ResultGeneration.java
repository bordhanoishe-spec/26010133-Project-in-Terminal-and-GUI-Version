
package onlineexam;

import javax.swing.*;

public class ResultGeneration extends Main {

    public void showGeneration() {

        JFrame frame = new JFrame("Result Generation");

        JLabel title = new JLabel("RESULT GENERATION");
        title.setBounds(110, 20, 250, 30);

        JLabel student = new JLabel("Student Name:");
        student.setBounds(40, 80, 120, 30);

        JTextField studentField = new JTextField();
        studentField.setBounds(170, 80, 170, 30);

        JLabel exam = new JLabel("Exam Name:");
        exam.setBounds(40, 130, 120, 30);

        JTextField examField = new JTextField();
        examField.setBounds(170, 130, 170, 30);

        JLabel total = new JLabel("Total Marks:");
        total.setBounds(40, 180, 120, 30);

        JTextField totalField = new JTextField();
        totalField.setBounds(170, 180, 170, 30);

        JLabel obtained = new JLabel("Obtained Marks:");
        obtained.setBounds(40, 230, 120, 30);

        JTextField obtainedField = new JTextField();
        obtainedField.setBounds(170, 230, 170, 30);

        JButton generate = new JButton("Generate Result");
        generate.setBounds(110, 290, 160, 35);

        generate.addActionListener(e -> {

            String studentName = studentField.getText();
            String examName = examField.getText();

            try {

                double totalMarks =
                    Double.parseDouble(totalField.getText());

                double obtainedMarks =
                    Double.parseDouble(obtainedField.getText());

                if (studentName.isEmpty() || examName.isEmpty()
                    || totalMarks <= 0 || obtainedMarks < 0
                    || obtainedMarks > totalMarks) {

                    showMessage("Please enter valid information!");

                } else {

                    double percentage =
                        (obtainedMarks / totalMarks) * 100;

                    String status;

                    if (percentage >= 40) {
                        status = "PASS";
                    } else {
                        status = "FAIL";
                    }

                    showMessage(
                        "Student Name: " + studentName
                        + "\nExam Name: " + examName
                        + "\nTotal Marks: " + totalMarks
                        + "\nObtained Marks: " + obtainedMarks
                        + "\nPercentage: "
                        + String.format("%.2f", percentage) + "%"
                        + "\nResult: " + status
                    );
                }

            } catch (NumberFormatException ex) {

                showMessage("Please enter valid numbers!");
            }
        });

        frame.add(title);
        frame.add(student);
        frame.add(studentField);
        frame.add(exam);
        frame.add(examField);
        frame.add(total);
        frame.add(totalField);
        frame.add(obtained);
        frame.add(obtainedField);
        frame.add(generate);

        frame.setSize(400, 400);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
    }
}
