package edu.ptithcm.view.room;

import javax.swing.*;
import java.awt.*;

public class AddRoomView extends JFrame {

    public JTextField txtRoomNumber, txtRoomTypeId, txtCapacity;
    public JComboBox<String> cbStatus;
    public JButton btnSave;

    public AddRoomView() {
        setTitle("Add Room");
        setSize(400, 300);
        setLayout(new GridLayout(5, 2, 10, 10));
        setLocationRelativeTo(null);

        add(new JLabel("Room Number:"));
        txtRoomNumber = new JTextField();
        add(txtRoomNumber);

        add(new JLabel("Room Type ID:"));
        txtRoomTypeId = new JTextField();
        add(txtRoomTypeId);

        add(new JLabel("Capacity:"));
        txtCapacity = new JTextField();
        add(txtCapacity);

        add(new JLabel("Status:"));
        cbStatus = new JComboBox<>(new String[]{"EMPTY", "FULL", "SERVICE"});
        add(cbStatus);

        btnSave = new JButton("Save");
        add(btnSave);

        setVisible(true);
    }
}
