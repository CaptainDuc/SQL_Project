package edu.ptithcm.view.staff;

import edu.ptithcm.model.Staff;
import java.awt.*;
import javax.swing.*;

public class EditStaffView extends JFrame {

    public JTextField txtName, txtRole, txtPhone;
    public JButton btnSave;

    public EditStaffView(Staff s) {
        setTitle("Edit Staff");
        setSize(400, 250);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(4, 2, 10, 10));

        add(new JLabel("Name:"));
        txtName = new JTextField(s.getName());
        add(txtName);

        add(new JLabel("Role:"));
        txtRole = new JTextField(s.getRole());
        add(txtRole);

        add(new JLabel("Phone:"));
        txtPhone = new JTextField(s.getPhone());
        add(txtPhone);

        btnSave = new JButton("Save");
        add(btnSave);

        setVisible(true);
    }
}
