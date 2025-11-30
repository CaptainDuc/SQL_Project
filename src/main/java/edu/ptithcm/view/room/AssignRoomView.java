package edu.ptithcm.view.room;

import java.awt.*;
import javax.swing.*;

public class AssignRoomView extends JFrame {

    public JTextField txtRoomId, txtStaffId, txtPatientId, txtEndDate;
    public JButton btnAssign;

    public AssignRoomView() {
        setTitle("Assign Room");
        setSize(400, 300);
        setLayout(new GridLayout(5, 2, 10, 10));
        setLocationRelativeTo(null);

        add(new JLabel("Room ID:"));
        txtRoomId = new JTextField();
        add(txtRoomId);

        add(new JLabel("Staff ID:"));
        txtStaffId = new JTextField();
        add(txtStaffId);

        add(new JLabel("Patient ID:"));
        txtPatientId = new JTextField();
        add(txtPatientId);

        add(new JLabel("End Date (YYYY-MM-DD):"));
        txtEndDate = new JTextField();
        add(txtEndDate);

        btnAssign = new JButton("Assign");
        add(btnAssign);

        setVisible(true);
    }
}
