package edu.ptithcm.controller;

import edu.ptithcm.dao.RoomAssignmentDAO;
import edu.ptithcm.dao.RoomDAO;
import edu.ptithcm.model.Room;
import edu.ptithcm.model.RoomAssignment;
import edu.ptithcm.view.room.AddRoomView;
import edu.ptithcm.view.room.AssignRoomView;
import edu.ptithcm.view.room.ViewRoomView;
import java.util.List;
import javax.swing.*;

public class RoomController {

    private final RoomDAO roomDAO = new RoomDAO();
    private final RoomAssignmentDAO assignDAO = new RoomAssignmentDAO();
    private final ViewRoomView view;

    public RoomController(ViewRoomView view) {
        this.view = view;
    }

    public void loadRooms() {
        try {
            List<Room> rooms = roomDAO.getAll();
            view.loadRoomTable(rooms);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Failed to load rooms.");
        }
    }

    public void openAddRoom() {
        AddRoomView v = new AddRoomView();

        v.btnSave.addActionListener(e -> {
            try {
                Room r = new Room();
                r.setRoomNumber(Integer.parseInt(v.txtRoomNumber.getText()));
                r.setRoomTypeId(Integer.parseInt(v.txtRoomTypeId.getText()));
                r.setCapacity(Integer.parseInt(v.txtCapacity.getText()));
                r.setStatus(v.cbStatus.getSelectedItem().toString());

                roomDAO.add(r);

                JOptionPane.showMessageDialog(v, "Room added.");
                loadRooms();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(v, "Error adding room.");
            }
        });

        v.setVisible(true);
    }

    public void deleteRoom(int id) {
        if (id == -1) {
            JOptionPane.showMessageDialog(view, "Please select a room.");
            return;
        }

        try {
            roomDAO.delete(id);
            loadRooms();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Error deleting room.");
        }
    }

    public void openAssignRoom() {
        AssignRoomView v = new AssignRoomView();

        v.btnAssign.addActionListener(e -> {
            try {
                RoomAssignment ra = new RoomAssignment();
                ra.setRoomId(Integer.parseInt(v.txtRoomId.getText()));
                ra.setStaffId(Integer.parseInt(v.txtStaffId.getText()));
                ra.setPatientId(Integer.parseInt(v.txtPatientId.getText()));
                ra.setEndDate(java.sql.Date.valueOf(v.txtEndDate.getText()));

                assignDAO.add(ra);

                JOptionPane.showMessageDialog(v, "Room assigned.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(v, "Room assignment failed.");
            }
        });

        v.setVisible(true);
    }
}
