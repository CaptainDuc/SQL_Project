package edu.ptithcm.view.medicine;

import java.awt.*;
import javax.swing.*;

public class AddMedicineView extends JFrame {

    public JTextField txtName, txtType, txtStock;
    public JButton btnSave;

    public AddMedicineView() {
        setTitle("Add Medicine");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 2, 10, 10));

        add(new JLabel("Name:"));
        txtName = new JTextField();
        add(txtName);

        add(new JLabel("Type:"));
        txtType = new JTextField();
        add(txtType);

        add(new JLabel("Stock:"));
        txtStock = new JTextField();
        add(txtStock);

        btnSave = new JButton("Save");
        add(btnSave);

        setVisible(true);
    }
}
