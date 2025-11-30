package edu.ptithcm.view.department;

import edu.ptithcm.model.Department;
import java.awt.*;
import javax.swing.*;

public class EditDepartmentView extends JFrame {

    public JTextField txtName, txtLocation;
    public JButton btnSave;

    public EditDepartmentView(Department d) {
        setTitle("Edit Department");
        setSize(400, 200);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(3, 2, 10, 10));

        add(new JLabel("Name:"));
        txtName = new JTextField(d.getName());
        add(txtName);

        add(new JLabel("Location:"));
        txtLocation = new JTextField(d.getLocation());
        add(txtLocation);

        btnSave = new JButton("Save");
        add(btnSave);

        setVisible(true);
    }
}
