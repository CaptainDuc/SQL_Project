package edu.ptithcm.view.doctor;

import java.awt.*;
import javax.swing.*;

public class AddDoctorView extends JFrame {

    public JTextField txtFirstName, txtLastName, txtSpecialty, txtPhone;
    public JButton btnSave;

    public AddDoctorView() {
        setTitle("Add Doctor");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 2, 10, 10));

        add(new JLabel("First Name:"));
        txtFirstName = new JTextField();
        add(txtFirstName);

        add(new JLabel("Last Name:"));
        txtLastName = new JTextField();
        add(txtLastName);

        add(new JLabel("Specialty:"));
        txtSpecialty = new JTextField();
        add(txtSpecialty);

        add(new JLabel("Phone:"));
        txtPhone = new JTextField();
        add(txtPhone);

        btnSave = new JButton("Save");
        add(btnSave);

        setVisible(true);
    }
}
