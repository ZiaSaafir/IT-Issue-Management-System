package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.Issue;
import service.DataStore;

public class AdminPanel extends JPanel {

    JTable table;
    DefaultTableModel model;

    public AdminPanel() {

        setLayout(null);

        JButton logout = new JButton("Logout");
        logout.setBounds(10, 10, 100, 30);
        add(logout);

        logout.addActionListener(e -> MainFrame.showLogin());

        String[] cols = {"ID", "Description", "Status", "Reported By", "Assigned To"};

        model = new DefaultTableModel(cols, 0);

        table = new JTable(model);

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(50, 60, 780, 300);
        add(sp);

        JButton refresh = new JButton("Refresh");
        refresh.setBounds(200, 380, 120, 30);
        add(refresh);

        JButton delete = new JButton("Delete Issue");
        delete.setBounds(350, 380, 150, 30);
        add(delete);

        refresh.addActionListener(e -> loadData());
        delete.addActionListener(e -> deleteIssue());

        loadData();
    }

    void loadData() {

        model.setRowCount(0);

        for (Issue i : DataStore.issues) {

            model.addRow(new Object[]{
                    i.id,
                    i.description,
                    i.status,
                    i.reportedBy,
                    i.assignedTo
            });
        }
    }

    void deleteIssue() {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select Issue");
            return;
        }

        int id = (int) table.getValueAt(row, 0);

        Issue found = null;

        for (Issue i : DataStore.issues) {
            if (i.id == id) {
                found = i;
                break;
            }
        }

        if (found != null) {
            DataStore.issues.remove(found);
            JOptionPane.showMessageDialog(this, "Deleted Successfully");
            loadData();
        }
    }
}