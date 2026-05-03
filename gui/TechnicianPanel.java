package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.Issue;
import model.User;
import service.DataStore;

public class TechnicianPanel extends JPanel {

    JTable table;
    DefaultTableModel model;
    User user;

    public TechnicianPanel(User user) {

        this.user = user;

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

        JButton update = new JButton("Update Status");
        update.setBounds(350, 380, 160, 30);
        add(update);

        refresh.addActionListener(e -> loadData());
        update.addActionListener(e -> updateStatus());

        loadData();
    }

    void loadData() {

        model.setRowCount(0);

        for (Issue i : DataStore.issues) {

            String assigned = (i.assignedTo == null) ? "Not Assigned" : i.assignedTo;

            // SHOW ONLY IF:
            // 1. assigned to this technician OR
            // 2. not assigned yet (so technician can take work)
            if (assigned.equalsIgnoreCase(user.name) ||
                assigned.equalsIgnoreCase("Not Assigned")) {

                model.addRow(new Object[]{
                        i.id,
                        i.description,
                        i.status,
                        i.reportedBy,
                        assigned
                });
            }
        }
    }

    void updateStatus() {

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

        String[] options = {"In Progress", "Resolved"};

        String status = (String) JOptionPane.showInputDialog(
                this,
                "Select Status",
                "Update Status",
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]
        );

        if (status != null) {
            selected.status = status;
            JOptionPane.showMessageDialog(this, "Updated Successfully");
            loadData();
        }
    }
}