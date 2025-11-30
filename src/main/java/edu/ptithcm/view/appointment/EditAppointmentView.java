package edu.ptithcm.view.appointment;

import edu.ptithcm.model.Appointment;
import java.awt.*;
import javax.swing.*;

public class EditAppointmentView extends JFrame {

    public JTextField txtPatientId, txtDoctorId, txtDate, txtTime, txtStatus;
    public JButton btnSave;

    public EditAppointmentView(Appointment a) {
        setTitle("Edit Appointment");
        setSize(450, 300);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(6, 2, 10, 10));

        add(new JLabel("Patient ID:"));
        txtPatientId = new JTextField(String.valueOf(a.getPatientId()));
        add(txtPatientId);

        add(new JLabel("Doctor ID:"));
        txtDoctorId = new JTextField(String.valueOf(a.getDoctorId()));
        add(txtDoctorId);

        add(new JLabel("Date:"));
        txtDate = new JTextField(String.valueOf(a.getDate()));
        add(txtDate);

        add(new JLabel("Time:"));
        txtTime = new JTextField(String.valueOf(a.getTime()));
        add(txtTime);

        add(new JLabel("Status:"));
        txtStatus = new JTextField(a.getStatus());
        add(txtStatus);

        btnSave = new JButton("Save");
        add(btnSave);

        setVisible(true);
    }
}
