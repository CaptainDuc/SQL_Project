package edu.ptithcm.view.prescription;

import edu.ptithcm.controller.PrescriptionController;
import edu.ptithcm.model.Prescription;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ViewPrescriptionView extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    private JButton btnAdd, btnEdit, btnDelete, btnRefresh;

    private PrescriptionController controller = new PrescriptionController(
        this
    );

    public ViewPrescriptionView() {
        setTitle("Prescription Management");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout(10, 10));

        model = new DefaultTableModel(
            new String[] {
                "ID",
                "Patient ID",
                "Doctor ID",
                "Medicine ID",
                "Dosage",
                "Date",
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

        btnAdd.addActionListener(e -> controller.openAdd());
        btnEdit.addActionListener(e ->
            controller.openEdit(getSelectedId(), getSelectedPrescription())
        );
        btnDelete.addActionListener(e ->
            controller.deletePrescription(getSelectedId())
        );
        btnRefresh.addActionListener(e -> controller.loadPrescriptions());

        controller.loadPrescriptions();
        setVisible(true);
    }

    public void loadTable(List<Prescription> list) {
        model.setRowCount(0);
        for (Prescription p : list) {
            model.addRow(
                new Object[] {
                    p.getPrescriptionId(),
                    p.getPatientId(),
                    p.getDoctorId(),
                    p.getMedicineId(),
                    p.getDosage(),
                    p.getDate(),
                }
            );
        }
    }

    private int getSelectedId() {
        int row = table.getSelectedRow();
        if (row == -1) return -1;

        return Integer.parseInt(model.getValueAt(row, 0).toString());
    }

    private Prescription getSelectedPrescription() {
        int row = table.getSelectedRow();
        if (row == -1) return null;

        return new Prescription(
            Integer.parseInt(model.getValueAt(row, 0).toString()),
            Integer.parseInt(model.getValueAt(row, 1).toString()),
            Integer.parseInt(model.getValueAt(row, 2).toString()),
            Integer.parseInt(model.getValueAt(row, 3).toString()),
            model.getValueAt(row, 4).toString(),
            java.sql.Date.valueOf(model.getValueAt(row, 5).toString())
        );
    }
}
