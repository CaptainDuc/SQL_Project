package edu.ptithcm.view.billing;

import edu.ptithcm.model.Billing;
import java.awt.*;
import javax.swing.*;

public class EditBillingView extends JFrame {

    public JTextField txtPatientId, txtAmount, txtStatus, txtDate;
    public JButton btnSave;

    public EditBillingView(Billing b) {
        setTitle("Edit Billing");
        setSize(450, 300);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(5, 2, 10, 10));

        add(new JLabel("Patient ID:"));
        txtPatientId = new JTextField(String.valueOf(b.getPatientId()));
        add(txtPatientId);

        add(new JLabel("Amount:"));
        txtAmount = new JTextField(String.valueOf(b.getAmount()));
        add(txtAmount);

        add(new JLabel("Status:"));
        txtStatus = new JTextField(b.getStatus());
        add(txtStatus);

        add(new JLabel("Date:"));
        txtDate = new JTextField(String.valueOf(b.getDate()));
        add(txtDate);

        btnSave = new JButton("Save");
        add(btnSave);

        setVisible(true);
    }
}
