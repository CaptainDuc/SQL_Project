package edu.ptithcm.view.room;

import edu.ptithcm.controller.RoomController;
import edu.ptithcm.model.Room;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ViewRoomView extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    private JButton btnAdd, btnAssign, btnDelete, btnRefresh;

    private RoomController controller = new RoomController(this);

    public ViewRoomView() {
        setTitle("Room Management");
        setSize(750, 500);
        setLayout(new BorderLayout(10, 10));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        model = new DefaultTableModel(
            new String[] {
                "ID",
                "Room Number",
                "Type ID",
                "Capacity",
                "Status",
            },
            0
        );
        table = new JTable(model);

        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout());
        btnAdd = new JButton("Add");
        btnAssign = new JButton("Assign");
        btnDelete = new JButton("Delete");
        btnRefresh = new JButton("Refresh");

        bottom.add(btnAdd);
        bottom.add(btnAssign);
        bottom.add(btnDelete);
        bottom.add(btnRefresh);

        add(bottom, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> controller.openAddRoom());
        btnAssign.addActionListener(e -> controller.openAssignRoom());
        btnDelete.addActionListener(e ->
            controller.deleteRoom(getSelectedId())
        );
        btnRefresh.addActionListener(e -> controller.loadRooms());

        controller.loadRooms();
        setVisible(true);
    }

    public void loadRoomTable(List<Room> rooms) {
        model.setRowCount(0);
        for (Room r : rooms) {
            model.addRow(
                new Object[] {
                    r.getRoomId(),
                    r.getRoomNumber(),
                    r.getRoomTypeId(),
                    r.getCapacity(),
                    r.getStatus(),
                }
            );
        }
    }

    private int getSelectedId() {
        int row = table.getSelectedRow();
        if (row == -1) return -1;
        return Integer.parseInt(model.getValueAt(row, 0).toString());
    }
}
