package edu.ptithcm.view.staff;

import edu.ptithcm.controller.StaffController;
import edu.ptithcm.model.Staff;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ViewStaffView extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    private JButton btnAdd, btnEdit, btnDelete, btnRefresh;

    private StaffController controller = new StaffController(this);

    public ViewStaffView() {
        setTitle("Staff Management");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout(10, 10));

        model = new DefaultTableModel(
            new String[] { "ID", "Name", "Role", "Phone" },
            0
        );
        table = new JTable(model);

        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout());

        btnAdd = new JButton("Add");
        btnEdit = new JButton("Edit");
        btnDelete = new JButton("Delete");
        btnRefresh = new JButton("Refresh");

        bottom.add(btnAdd);
        bottom.add(btnEdit);
        bottom.add(btnDelete);
        bottom.add(btnRefresh);

        add(bottom, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> controller.openAdd());
        btnEdit.addActionListener(e ->
            controller.openEdit(getSelectedId(), getSelectedStaff())
        );
        btnDelete.addActionListener(e ->
            controller.deleteStaff(getSelectedId())
        );
        btnRefresh.addActionListener(e -> controller.loadStaffs());

        controller.loadStaffs();
        setVisible(true);
    }

    public void loadTable(List<Staff> list) {
        model.setRowCount(0);
        for (Staff s : list) {
            model.addRow(
                new Object[] {
                    s.getStaffId(),
                    s.getName(),
                    s.getRole(),
                    s.getPhone(),
                }
            );
        }
    }

    private int getSelectedId() {
        int row = table.getSelectedRow();
        if (row == -1) return -1;
        return Integer.parseInt(model.getValueAt(row, 0).toString());
    }

    private Staff getSelectedStaff() {
        int row = table.getSelectedRow();
        if (row == -1) return null;

        return new Staff(
            Integer.parseInt(model.getValueAt(row, 0).toString()),
            model.getValueAt(row, 1).toString(),
            model.getValueAt(row, 2).toString(),
            model.getValueAt(row, 3).toString()
        );
    }
}
