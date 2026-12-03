
package onlineexam;

import javax.swing.*;

public class Main {

    // Common method for all child classes
    public void showMessage(String message) {
        JOptionPane.showMessageDialog(null, message);
    }

    public static void main(String[] args) {

        Login login = new Login();
        login.showLogin();
    }
}
