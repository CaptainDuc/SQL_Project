package edu.ptithcm.view.doctor;

import edu.ptithcm.model.Doctor;
import java.awt.*;
import javax.swing.*;

public class EditDoctorView extends JFrame {

    public JTextField txtFirstName, txtLastName, txtSpecialty, txtPhone;
    public JButton btnSave;

    public EditDoctorView(Doctor d) {
        setTitle("Edit Doctor");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 2, 10, 10));

        add(new JLabel("First Name:"));
        txtFirstName = new JTextField(d.getFirstName());
        add(txtFirstName);

        add(new JLabel("Last Name:"));
        txtLastName = new JTextField(d.getLastName());
        add(txtLastName);

        add(new JLabel("Specialty:"));
        txtSpecialty = new JTextField(d.getSpecialty());
        add(txtSpecialty);

        add(new JLabel("Phone:"));
        txtPhone = new JTextField(d.getPhone());
        add(txtPhone);

        btnSave = new JButton("Save");
        add(btnSave);

        setVisible(true);
    }
}
