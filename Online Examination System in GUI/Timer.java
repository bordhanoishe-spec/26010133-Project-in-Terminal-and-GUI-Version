
package onlineexam;

import javax.swing.*;

public class Timer extends Main {

    public void showTimer() {

        JFrame frame = new JFrame("Exam Timer");

        JLabel title = new JLabel("Exam Time");
        title.setBounds(130, 30, 150, 30);

        JLabel time = new JLabel("60 Seconds");
        time.setBounds(130, 90, 150, 40);

        JButton start = new JButton("Start Timer");
        start.setBounds(120, 160, 130, 35);

        start.addActionListener(e -> {

            start.setEnabled(false);

            final int[] seconds = {60};

            javax.swing.Timer timer =
                new javax.swing.Timer(1000, event -> {

                seconds[0]--;

                time.setText(seconds[0] + " Seconds");

                if (seconds[0] == 0) {

                    ((javax.swing.Timer) event.getSource()).stop();

                    showMessage("Time is Over!");

                    start.setEnabled(true);
                }
            });

            timer.start();
        });

        frame.add(title);
        frame.add(time);
        frame.add(start);

        frame.setSize(400, 280);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
    }
}
