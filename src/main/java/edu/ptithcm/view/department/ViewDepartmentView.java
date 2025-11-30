package edu.ptithcm.view.department;

import edu.ptithcm.controller.DepartmentController;
import edu.ptithcm.model.Department;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ViewDepartmentView extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    private JButton btnAdd, btnEdit, btnDelete, btnRefresh;

    private DepartmentController controller = new DepartmentController(this);

    public ViewDepartmentView() {
        setTitle("Department Management");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout(10, 10));

        model = new DefaultTableModel(
            new String[] { "ID", "Name", "Location" },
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
            controller.openEdit(getSelectedId(), getSelectedDepartment())
        );
        btnDelete.addActionListener(e ->
            controller.deleteDepartment(getSelectedId())
        );
        btnRefresh.addActionListener(e -> controller.loadDepartments());

        controller.loadDepartments();
        setVisible(true);
    }

    public void loadTable(List<Department> list) {
        model.setRowCount(0);
        for (Department d : list) {
            model.addRow(
                new Object[] {
                    d.getDepartmentId(),
                    d.getName(),
                    d.getLocation(),
                }
            );
        }
    }

    private int getSelectedId() {
        int row = table.getSelectedRow();
        if (row == -1) return -1;
        return Integer.parseInt(model.getValueAt(row, 0).toString());
    }

    private Department getSelectedDepartment() {
        int row = table.getSelectedRow();
        if (row == -1) return null;

        return new Department(
            Integer.parseInt(model.getValueAt(row, 0).toString()),
            model.getValueAt(row, 1).toString(),
            model.getValueAt(row, 2).toString()
        );
    }
}
