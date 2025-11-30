package edu.ptithcm.view.doctor;

import edu.ptithcm.controller.DoctorController;
import edu.ptithcm.model.Doctor;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ViewDoctorView extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    private JButton btnAdd, btnEdit, btnDelete, btnRefresh;
    private DoctorController controller = new DoctorController(this);

    public ViewDoctorView() {
        setTitle("Doctor Management");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        model = new DefaultTableModel(
            new String[] {
                "ID",
                "First Name",
                "Last Name",
                "Specialty",
                "Phone",
            },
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

        btnAdd.addActionListener(e -> controller.openAddDoctor());
        btnEdit.addActionListener(e -> {
            int id = getSelectedDoctorId();
            Doctor d = getSelectedDoctor();
            controller.openEditDoctor(id, d);
        });
        btnDelete.addActionListener(e ->
            controller.deleteDoctor(getSelectedDoctorId())
        );
        btnRefresh.addActionListener(e -> controller.loadDoctors());

        controller.loadDoctors();
        setVisible(true);
    }

    public void loadTable(List<Doctor> list) {
        model.setRowCount(0);
        for (Doctor d : list) {
            model.addRow(
                new Object[] {
                    d.getDoctorId(),
                    d.getFirstName(),
                    d.getLastName(),
                    d.getSpecialty(),
                    d.getPhone(),
                }
            );
        }
    }

    private int getSelectedDoctorId() {
        int row = table.getSelectedRow();
        if (row == -1) return -1;
        return Integer.parseInt(model.getValueAt(row, 0).toString());
    }

    private Doctor getSelectedDoctor() {
        int row = table.getSelectedRow();
        if (row == -1) return null;

        return new Doctor(
            Integer.parseInt(model.getValueAt(row, 0).toString()),
            model.getValueAt(row, 1).toString(),
            model.getValueAt(row, 2).toString(),
            model.getValueAt(row, 3).toString(),
            model.getValueAt(row, 4).toString()
        );
    }
}
