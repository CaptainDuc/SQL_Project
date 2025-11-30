package edu.ptithcm.view.prescription;

import edu.ptithcm.model.Prescription;
import java.awt.*;
import javax.swing.*;

public class EditPrescriptionView extends JFrame {

    public JTextField txtPatientId, txtDoctorId, txtMedicineId, txtDosage, txtDate;
    public JButton btnSave;

    public EditPrescriptionView(Prescription p) {
        setTitle("Edit Prescription");
        setSize(450, 300);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(6, 2, 10, 10));

        add(new JLabel("Patient ID:"));
        txtPatientId = new JTextField(String.valueOf(p.getPatientId()));
        add(txtPatientId);

        add(new JLabel("Doctor ID:"));
        txtDoctorId = new JTextField(String.valueOf(p.getDoctorId()));
        add(txtDoctorId);

        add(new JLabel("Medicine ID:"));
        txtMedicineId = new JTextField(String.valueOf(p.getMedicineId()));
        add(txtMedicineId);

        add(new JLabel("Dosage:"));
        txtDosage = new JTextField(p.getDosage());
        add(txtDosage);

        add(new JLabel("Date:"));
        txtDate = new JTextField(String.valueOf(p.getDate()));
        add(txtDate);

        btnSave = new JButton("Save");
        add(btnSave);

        setVisible(true);
    }
}
