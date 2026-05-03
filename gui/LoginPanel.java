package gui;

import javax.swing.*;
import model.User;
import service.AuthService;

public class LoginPanel extends JPanel {

    JTextField usernameField;
    JPasswordField passwordField;

    public LoginPanel() {

        setLayout(null);

        JLabel u = new JLabel("Username");
        u.setBounds(300, 100, 100, 25);
        add(u);

        usernameField = new JTextField();
        usernameField.setBounds(400, 100, 150, 25);
        add(usernameField);

        JLabel p = new JLabel("Password");
        p.setBounds(300, 140, 100, 25);
        add(p);

        passwordField = new JPasswordField();
        passwordField.setBounds(400, 140, 150, 25);
        add(passwordField);

        JButton btn = new JButton("Login");
        btn.setBounds(400, 180, 100, 30);
        add(btn);

        btn.addActionListener(e -> login());
    }

    void login() {

        String u = usernameField.getText();
        String p = new String(passwordField.getPassword());

        User user = AuthService.login(u, p);

        if (user == null) {
            JOptionPane.showMessageDialog(this, "Invalid Login");
            return;
        }

        if (user.role.equals("Student") || user.role.equals("Teacher")) {
            MainFrame.setPanel(new ReportIssuePanel(user));
        }
        else if (user.role.equals("ITStaff")) {
            MainFrame.setPanel(new ITStaffPanel());
        }
        else if (user.role.equals("Technician")) {
            MainFrame.setPanel(new TechnicianPanel(user));
        }
        else if (user.role.equals("Admin")) {
            MainFrame.setPanel(new AdminPanel());
        }
    }
}