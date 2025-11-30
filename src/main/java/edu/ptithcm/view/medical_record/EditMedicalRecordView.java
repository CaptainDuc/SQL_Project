package edu.ptithcm.view.medical_record;

import edu.ptithcm.model.MedicalRecord;
import java.awt.*;
import javax.swing.*;

public class EditMedicalRecordView extends JFrame {

    public JTextField txtPatientId, txtDoctorId, txtDiagnosis, txtTreatment, txtDate;
    public JButton btnSave;

    public EditMedicalRecordView(MedicalRecord r) {
        setTitle("Edit Medical Record");
        setSize(500, 300);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(6, 2, 10, 10));

        add(new JLabel("Patient ID:"));
        txtPatientId = new JTextField(String.valueOf(r.getPatientId()));
        add(txtPatientId);

        add(new JLabel("Doctor ID:"));
        txtDoctorId = new JTextField(String.valueOf(r.getDoctorId()));
        add(txtDoctorId);

        add(new JLabel("Diagnosis:"));
        txtDiagnosis = new JTextField(r.getDiagnosis());
        add(txtDiagnosis);

        add(new JLabel("Treatment:"));
        txtTreatment = new JTextField(r.getTreatment());
        add(txtTreatment);

        add(new JLabel("Date:"));
        txtDate = new JTextField(String.valueOf(r.getDate()));
        add(txtDate);

        btnSave = new JButton("Save");
        add(btnSave);

        setVisible(true);
    }
}
