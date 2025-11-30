package edu.ptithcm.view.medicine;

import edu.ptithcm.model.Medicine;
import java.awt.*;
import javax.swing.*;

public class EditMedicineView extends JFrame {

    public JTextField txtName, txtType, txtStock;
    public JButton btnSave;

    public EditMedicineView(Medicine m) {
        setTitle("Edit Medicine");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 2, 10, 10));

        add(new JLabel("Name:"));
        txtName = new JTextField(m.getName());
        add(txtName);

        add(new JLabel("Type:"));
        txtType = new JTextField(m.getType());
        add(txtType);

        add(new JLabel("Stock:"));
        txtStock = new JTextField(String.valueOf(m.getStock()));
        add(txtStock);

        btnSave = new JButton("Save");
        add(btnSave);

        setVisible(true);
    }
}
