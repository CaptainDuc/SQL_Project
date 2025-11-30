package edu.ptithcm.view.patient;

import edu.ptithcm.model.Patient;
import java.awt.*;
import javax.swing.*;

public class EditPatientView extends JFrame {

    public JTextField txtFirstName, txtLastName, txtDob, txtPhone, txtAddress;
    public JButton btnSave;

    public EditPatientView(Patient p) {
        setTitle("Edit Patient");
        setSize(450, 300);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(6, 2, 10, 10));

        add(new JLabel("First Name:"));
        txtFirstName = new JTextField(p.getFirstName());
        add(txtFirstName);

        add(new JLabel("Last Name:"));
        txtLastName = new JTextField(p.getLastName());
        add(txtLastName);

        add(new JLabel("DOB (YYYY-MM-DD):"));
        txtDob = new JTextField(String.valueOf(p.getDob()));
        add(txtDob);

        add(new JLabel("Phone:"));
        txtPhone = new JTextField(p.getPhone());
        add(txtPhone);

        add(new JLabel("Address:"));
        txtAddress = new JTextField(p.getAddress());
        add(txtAddress);

        btnSave = new JButton("Save");
        add(btnSave);

        setVisible(true);
    }
}
