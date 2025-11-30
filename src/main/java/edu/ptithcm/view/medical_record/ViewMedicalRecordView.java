package edu.ptithcm.view.medical_record;

import edu.ptithcm.controller.MedicalRecordController;
import edu.ptithcm.model.MedicalRecord;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ViewMedicalRecordView extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    private JButton btnAdd, btnEdit, btnDelete, btnRefresh;

    private MedicalRecordController controller = new MedicalRecordController(
        this
    );

    public ViewMedicalRecordView() {
        setTitle("Medical Record Management");
        setSize(1000, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout(10, 10));

        model = new DefaultTableModel(
            new String[] {
                "ID",
                "Patient ID",
                "Doctor ID",
                "Diagnosis",
                "Treatment",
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
            controller.openEdit(getSelectedId(), getSelectedRecord())
        );
        btnDelete.addActionListener(e ->
            controller.deleteMedicalRecord(getSelectedId())
        );
        btnRefresh.addActionListener(e -> controller.loadMedicalRecords());

        controller.loadMedicalRecords();
        setVisible(true);
    }

    public void loadTable(List<MedicalRecord> list) {
        model.setRowCount(0);
        for (MedicalRecord r : list) {
            model.addRow(
                new Object[] {
                    r.getRecordId(),
                    r.getPatientId(),
                    r.getDoctorId(),
                    r.getDiagnosis(),
                    r.getTreatment(),
                    r.getDate(),
                }
            );
        }
    }

    private int getSelectedId() {
        int row = table.getSelectedRow();
        if (row == -1) return -1;

        return Integer.parseInt(model.getValueAt(row, 0).toString());
    }

    private MedicalRecord getSelectedRecord() {
        int row = table.getSelectedRow();
        if (row == -1) return null;

        return new MedicalRecord(
            Integer.parseInt(model.getValueAt(row, 0).toString()),
            Integer.parseInt(model.getValueAt(row, 1).toString()),
            Integer.parseInt(model.getValueAt(row, 2).toString()),
            model.getValueAt(row, 3).toString(),
            model.getValueAt(row, 4).toString(),
            java.sql.Date.valueOf(model.getValueAt(row, 5).toString())
        );
    }
}
