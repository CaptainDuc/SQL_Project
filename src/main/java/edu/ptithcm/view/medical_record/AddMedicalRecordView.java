package edu.ptithcm.view.medical_record;

import java.awt.*;
import javax.swing.*;

public class AddMedicalRecordView extends JFrame {

    public JTextField txtPatientId, txtDoctorId, txtDiagnosis, txtTreatment, txtDate;
    public JButton btnSave;

    public AddMedicalRecordView() {
        setTitle("Add Medical Record");
        setSize(500, 300);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(6, 2, 10, 10));

        add(new JLabel("Patient ID:"));
        txtPatientId = new JTextField();
        add(txtPatientId);

        add(new JLabel("Doctor ID:"));
        txtDoctorId = new JTextField();
        add(txtDoctorId);

        add(new JLabel("Diagnosis:"));
        txtDiagnosis = new JTextField();
        add(txtDiagnosis);

        add(new JLabel("Treatment:"));
        txtTreatment = new JTextField();
        add(txtTreatment);

        add(new JLabel("Date (YYYY-MM-DD):"));
        txtDate = new JTextField();
        add(txtDate);

        btnSave = new JButton("Save");
        add(btnSave);

        setVisible(true);
    }
}
