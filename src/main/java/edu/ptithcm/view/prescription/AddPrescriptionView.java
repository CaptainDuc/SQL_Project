package edu.ptithcm.view.prescription;

import java.awt.*;
import javax.swing.*;

public class AddPrescriptionView extends JFrame {

    public JTextField txtPatientId, txtDoctorId, txtMedicineId, txtDosage, txtDate;
    public JButton btnSave;

    public AddPrescriptionView() {
        setTitle("Add Prescription");
        setSize(450, 300);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(6, 2, 10, 10));

        add(new JLabel("Patient ID:"));
        txtPatientId = new JTextField();
        add(txtPatientId);

        add(new JLabel("Doctor ID:"));
        txtDoctorId = new JTextField();
        add(txtDoctorId);

        add(new JLabel("Medicine ID:"));
        txtMedicineId = new JTextField();
        add(txtMedicineId);

        add(new JLabel("Dosage:"));
        txtDosage = new JTextField();
        add(txtDosage);

        add(new JLabel("Date (YYYY-MM-DD):"));
        txtDate = new JTextField();
        add(txtDate);

        btnSave = new JButton("Save");
        add(btnSave);

        setVisible(true);
    }
}
