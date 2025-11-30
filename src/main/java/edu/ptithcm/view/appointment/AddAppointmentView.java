package edu.ptithcm.view.appointment;

import java.awt.*;
import javax.swing.*;

public class AddAppointmentView extends JFrame {

    public JTextField txtPatientId, txtDoctorId, txtDate, txtTime, txtStatus;
    public JButton btnSave;

    public AddAppointmentView() {
        setTitle("Add Appointment");
        setSize(450, 300);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(6, 2, 10, 10));

        add(new JLabel("Patient ID:"));
        txtPatientId = new JTextField();
        add(txtPatientId);

        add(new JLabel("Doctor ID:"));
        txtDoctorId = new JTextField();
        add(txtDoctorId);

        add(new JLabel("Date (YYYY-MM-DD):"));
        txtDate = new JTextField();
        add(txtDate);

        add(new JLabel("Time (HH:MM:SS):"));
        txtTime = new JTextField();
        add(txtTime);

        add(new JLabel("Status:"));
        txtStatus = new JTextField("SCHEDULED");
        add(txtStatus);

        btnSave = new JButton("Save");
        add(btnSave);

        setVisible(true);
    }
}
