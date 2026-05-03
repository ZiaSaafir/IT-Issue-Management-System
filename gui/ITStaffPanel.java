package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.Issue;
import service.DataStore;

public class ITStaffPanel extends JPanel {

    JTable table;
    DefaultTableModel model;

    public ITStaffPanel() {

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

        JButton assign = new JButton("Assign Technician");
        assign.setBounds(350, 380, 180, 30);
        add(assign);

        refresh.addActionListener(e -> loadData());
        assign.addActionListener(e -> assignTech());

        loadData();
    }

    void loadData() {

        model.setRowCount(0);

        for (Issue i : DataStore.issues) {

            String tech = (i.assignedTo == null) ? "Not Assigned" : i.assignedTo;

            model.addRow(new Object[]{
                    i.id,
                    i.description,
                    i.status,
                    i.reportedBy,
                    tech
            });
        }
    }

    void assignTech() {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select Issue");
            return;
        }

        int id = (int) table.getValueAt(row, 0);

        Issue selected = null;

        for (Issue i : DataStore.issues) {
            if (i.id == id) {
                selected = i;
                break;
            }
        }

        if (selected == null) return;

        String tech = JOptionPane.showInputDialog(this, "Enter Technician Name");

        if (tech == null || tech.trim().isEmpty()) return;

        selected.assignedTo = tech;
        selected.status = "Assigned";

        JOptionPane.showMessageDialog(this, "Assigned Successfully");

        loadData();
    }
}