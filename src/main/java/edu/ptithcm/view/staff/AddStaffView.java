package edu.ptithcm.view.staff;

import java.awt.*;
import javax.swing.*;

public class AddStaffView extends JFrame {

    public JTextField txtName, txtRole, txtPhone;
    public JButton btnSave;

    public AddStaffView() {
        setTitle("Add Staff");
        setSize(400, 250);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(4, 2, 10, 10));

        add(new JLabel("Name:"));
        txtName = new JTextField();
        add(txtName);

        add(new JLabel("Role:"));
        txtRole = new JTextField();
        add(txtRole);

        add(new JLabel("Phone:"));
        txtPhone = new JTextField();
        add(txtPhone);

        btnSave = new JButton("Save");
        add(btnSave);

        setVisible(true);
    }
}
