import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class EmailRegistrationForm {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Email Registration Form");

        JLabel title = new JLabel("Email Registration Form");
        JLabel emailLabel = new JLabel("Email-ID:");
        JTextField emailField = new JTextField();

        JLabel passLabel = new JLabel("Password:");
        JPasswordField passField = new JPasswordField();

        JButton loginBtn = new JButton("Login");
        JButton cancelBtn = new JButton("Cancel");

        frame.setSize(400, 300);
        frame.setLayout(null);

        title.setBounds(80, 20, 250, 30);
        title.setFont(new Font("Arial", Font.BOLD, 16));

        emailLabel.setBounds(50, 70, 100, 25);
        emailField.setBounds(150, 70, 150, 25);

        passLabel.setBounds(50, 110, 100, 25);
        passField.setBounds(150, 110, 150, 25);

        loginBtn.setBounds(80, 170, 100, 30);
        cancelBtn.setBounds(200, 170, 100, 30);

        frame.add(title);
        frame.add(emailLabel);
        frame.add(emailField);
        frame.add(passLabel);
        frame.add(passField);
        frame.add(loginBtn);
        frame.add(cancelBtn);

        String correctEmail = "admin@gmail.com";
        String correctPassword = "12345";

        loginBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String email = emailField.getText();
                String password = new String(passField.getPassword());

                if (!email.equals(correctEmail)) {
                    JOptionPane.showMessageDialog(frame, "Invalid email-id");
                } 
                else if (!password.equals(correctPassword)) {
                    JOptionPane.showMessageDialog(frame, "Invalid password");
                } 
                else {
                    JOptionPane.showMessageDialog(frame, "Login Successfully");
                }
            }
        });

        cancelBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.getContentPane().removeAll();
                frame.repaint();
            }
        });

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
