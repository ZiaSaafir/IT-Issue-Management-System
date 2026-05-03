package gui;

import javax.swing.*;
import model.User;
import service.IssueService;

public class ReportIssuePanel extends JPanel {

    JTextArea area;
    User user;

    public ReportIssuePanel(User user) {

        this.user = user;

        setLayout(null);

        JButton logout = new JButton("Logout");
        logout.setBounds(10, 10, 100, 30);
        add(logout);

        logout.addActionListener(e -> MainFrame.showLogin());

        JLabel l = new JLabel("Report Issue");
        l.setBounds(350, 50, 200, 30);
        add(l);

        area = new JTextArea();

        JScrollPane sp = new JScrollPane(area);
        sp.setBounds(250, 100, 300, 150);
        add(sp);

        JButton btn = new JButton("Submit");
        btn.setBounds(330, 280, 120, 30);
        add(btn);

        btn.addActionListener(e -> submitIssue());
    }

    void submitIssue() {

        String text = area.getText();

        if (text == null || text.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter issue description");
            return;
        }

        IssueService.addIssue(text, user);

        JOptionPane.showMessageDialog(this, "Issue Submitted Successfully");

        area.setText("");
    }
}