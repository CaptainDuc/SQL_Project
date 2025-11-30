package edu.ptithcm.view.appointment;

import edu.ptithcm.controller.AppointmentController;
import edu.ptithcm.model.Appointment;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ViewAppointmentView extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    private JButton btnAdd, btnEdit, btnDelete, btnRefresh;

    private AppointmentController controller = new AppointmentController(this);

    public ViewAppointmentView() {
        setTitle("Appointment Management");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        model = new DefaultTableModel(
            new String[] {
                "ID",
                "Patient ID",
                "Doctor ID",
                "Date",
                "Time",
                "Status",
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
            controller.openEdit(getSelectedId(), getSelectedAppointment())
        );
        btnDelete.addActionListener(e ->
            controller.deleteAppointment(getSelectedId())
        );
        btnRefresh.addActionListener(e -> controller.loadAppointments());

        controller.loadAppointments();
        setVisible(true);
    }

    public void loadTable(List<Appointment> list) {
        model.setRowCount(0);
        for (Appointment a : list) {
            model.addRow(
                new Object[] {
                    a.getAppointmentId(),
                    a.getPatientId(),
                    a.getDoctorId(),
                    a.getDate(),
                    a.getTime(),
                    a.getStatus(),
                }
            );
        }
    }

    private int getSelectedId() {
        int row = table.getSelectedRow();
        if (row == -1) return -1;
        return Integer.parseInt(model.getValueAt(row, 0).toString());
    }

    private Appointment getSelectedAppointment() {
        int row = table.getSelectedRow();
        if (row == -1) return null;

        return new Appointment(
            Integer.parseInt(model.getValueAt(row, 0).toString()),
            Integer.parseInt(model.getValueAt(row, 1).toString()),
            Integer.parseInt(model.getValueAt(row, 2).toString()),
            java.sql.Date.valueOf(model.getValueAt(row, 3).toString()),
            java.sql.Time.valueOf(model.getValueAt(row, 4).toString()),
            model.getValueAt(row, 5).toString()
        );
    }
}
