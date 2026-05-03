package gui;

import javax.swing.*;

public class MainFrame {

    public static JFrame frame;

    public MainFrame() {

        frame = new JFrame("IT System");
        frame.setSize(900, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        frame.setVisible(true);

        showLogin();
    }

    public static void setPanel(JPanel panel) {

        frame.getContentPane().removeAll();
        panel.setBounds(0, 0, 900, 600);
        frame.add(panel);

        frame.revalidate();
        frame.repaint();
    }

    public static void showLogin() {
        setPanel(new LoginPanel());
    }
}