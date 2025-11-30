package edu.ptithcm.view.billing;

import java.awt.*;
import javax.swing.*;

public class AddBillingView extends JFrame {

    public JTextField txtPatientId, txtAmount, txtStatus, txtDate;
    public JButton btnSave;

    public AddBillingView() {
        setTitle("Add Billing Record");
        setSize(450, 300);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(5, 2, 10, 10));

        add(new JLabel("Patient ID:"));
        txtPatientId = new JTextField();
        add(txtPatientId);

        add(new JLabel("Amount:"));
        txtAmount = new JTextField();
        add(txtAmount);

        add(new JLabel("Status:"));
        txtStatus = new JTextField("UNPAID");
        add(txtStatus);

        add(new JLabel("Date (YYYY-MM-DD):"));
        txtDate = new JTextField();
        add(txtDate);

        btnSave = new JButton("Save");
        add(btnSave);

        setVisible(true);
    }
}
