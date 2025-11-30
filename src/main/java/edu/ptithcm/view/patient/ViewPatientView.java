package edu.ptithcm.view.patient;

import edu.ptithcm.controller.PatientController;
import edu.ptithcm.model.Patient;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ViewPatientView extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    private JButton btnAdd, btnEdit, btnDelete, btnRefresh;
    private PatientController controller = new PatientController(this);

    public ViewPatientView() {
        setTitle("Patient Management");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        model = new DefaultTableModel(
            new String[] {
                "ID",
                "First Name",
                "Last Name",
                "DOB",
                "Phone",
                "Address",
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

        btnAdd.addActionListener(e -> controller.openAddPatient());
        btnEdit.addActionListener(e ->
            controller.openEditPatient(getSelectedId(), getSelectedPatient())
        );
        btnDelete.addActionListener(e ->
            controller.deletePatient(getSelectedId())
        );
        btnRefresh.addActionListener(e -> controller.loadPatients());

        controller.loadPatients();
        setVisible(true);
    }

    public void loadTable(List<Patient> list) {
        model.setRowCount(0);
        for (Patient p : list) {
            model.addRow(
                new Object[] {
                    p.getPatientId(),
                    p.getFirstName(),
                    p.getLastName(),
                    p.getDob(),
                    p.getPhone(),
                    p.getAddress(),
                }
            );
        }
    }

    private int getSelectedId() {
        int row = table.getSelectedRow();
        if (row == -1) return -1;
        return Integer.parseInt(model.getValueAt(row, 0).toString());
    }

    private Patient getSelectedPatient() {
        int row = table.getSelectedRow();
        if (row == -1) return null;

        return new Patient(
            Integer.parseInt(model.getValueAt(row, 0).toString()),
            model.getValueAt(row, 1).toString(),
            model.getValueAt(row, 2).toString(),
            java.sql.Date.valueOf(model.getValueAt(row, 3).toString()),
            model.getValueAt(row, 4).toString(),
            model.getValueAt(row, 5).toString()
        );
    }
}
