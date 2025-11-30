package edu.ptithcm.view.department;

import java.awt.*;
import javax.swing.*;

public class AddDepartmentView extends JFrame {

    public JTextField txtName, txtLocation;
    public JButton btnSave;

    public AddDepartmentView() {
        setTitle("Add Department");
        setSize(400, 200);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(3, 2, 10, 10));

        add(new JLabel("Name:"));
        txtName = new JTextField();
        add(txtName);

        add(new JLabel("Location:"));
        txtLocation = new JTextField();
        add(txtLocation);

        btnSave = new JButton("Save");
        add(btnSave);

        setVisible(true);
    }
}
