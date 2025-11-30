package edu.ptithcm.view.patient;

import java.awt.*;
import javax.swing.*;

public class AddPatientView extends JFrame {

    public JTextField txtFirstName, txtLastName, txtDob, txtPhone, txtAddress;
    public JButton btnSave;

    public AddPatientView() {
        setTitle("Add Patient");
        setSize(450, 300);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(6, 2, 10, 10));

        add(new JLabel("First Name:"));
        txtFirstName = new JTextField();
        add(txtFirstName);

        add(new JLabel("Last Name:"));
        txtLastName = new JTextField();
        add(txtLastName);

        add(new JLabel("DOB (YYYY-MM-DD):"));
        txtDob = new JTextField();
        add(txtDob);

        add(new JLabel("Phone:"));
        txtPhone = new JTextField();
        add(txtPhone);

        add(new JLabel("Address:"));
        txtAddress = new JTextField();
        add(txtAddress);

        btnSave = new JButton("Save");
        add(btnSave);

        setVisible(true);
    }
}
