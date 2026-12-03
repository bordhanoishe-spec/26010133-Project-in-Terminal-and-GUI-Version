
package onlineexam;

import javax.swing.*;

public class ResultHistory extends Main {

    public void showHistory() {

        JFrame frame = new JFrame("Result History");

        JLabel title = new JLabel("RESULT HISTORY");
        title.setBounds(120, 20, 200, 30);

        JLabel student = new JLabel("Student Name:");
        student.setBounds(40, 80, 110, 30);

        JTextField studentField = new JTextField();
        studentField.setBounds(150, 80, 180, 30);

        JLabel exam = new JLabel("Exam Name:");
        exam.setBounds(40, 130, 110, 30);

        JTextField examField = new JTextField();
        examField.setBounds(150, 130, 180, 30);

        JLabel marks = new JLabel("Obtained Marks:");
        marks.setBounds(40, 180, 110, 30);

        JTextField marksField = new JTextField();
        marksField.setBounds(150, 180, 180, 30);

        JButton add = new JButton("Add Result");
        add.setBounds(120, 230, 140, 35);

        JTextArea historyArea = new JTextArea();
        historyArea.setEditable(false);

        JScrollPane scroll = new JScrollPane(historyArea);
        scroll.setBounds(40, 290, 300, 180);

        add.addActionListener(e -> {

            String studentName = studentField.getText();
            String examName = examField.getText();
            String obtainedMarks = marksField.getText();

            if (studentName.isEmpty()
                || examName.isEmpty()
                || obtainedMarks.isEmpty()) {

                showMessage("Please fill all fields!");

            } else {

                historyArea.append(
                    "Student: " + studentName
                    + "\nExam: " + examName
                    + "\nObtained Marks: " + obtainedMarks
                    + "\n--------------------------\n"
                );

                showMessage("Result Added to History!");

                studentField.setText("");
                examField.setText("");
                marksField.setText("");
            }
        });

        frame.add(title);
        frame.add(student);
        frame.add(studentField);
        frame.add(exam);
        frame.add(examField);
        frame.add(marks);
        frame.add(marksField);
        frame.add(add);
        frame.add(scroll);

        frame.setSize(400, 550);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
    }
}
