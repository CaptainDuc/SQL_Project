package edu.ptithcm.controller;

import edu.ptithcm.dao.StaffDAO;
import edu.ptithcm.model.Staff;
import edu.ptithcm.view.staff.AddStaffView;
import edu.ptithcm.view.staff.EditStaffView;
import edu.ptithcm.view.staff.ViewStaffView;
import java.util.List;
import javax.swing.*;

public class StaffController {

    private final StaffDAO dao = new StaffDAO();
    private final ViewStaffView view;

    public StaffController(ViewStaffView view) {
        this.view = view;
    }

    public void loadStaffs() {
        try {
            List<Staff> list = dao.getAll(); // FIX: ensure getAll() exists in DAO
            view.loadTable(list); // FIX: ensure ViewStaffView has loadTable
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Failed to load staff list.");
        }
    }

    public void openAdd() {
        AddStaffView v = new AddStaffView();

        v.btnSave.addActionListener(e -> {
            try {
                Staff s = new Staff();
                s.setName(v.txtName.getText());
                s.setRole(v.txtRole.getText());
                s.setPhone(v.txtPhone.getText());

                dao.add(s);
                JOptionPane.showMessageDialog(v, "Staff added.");
                loadStaffs();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(v, "Error adding staff.");
            }
        });

        v.setVisible(true);
    }

    public void openEdit(int id, Staff old) {
        if (id == -1) {
            JOptionPane.showMessageDialog(view, "Select a staff member.");
            return;
        }

        EditStaffView v = new EditStaffView(old);

        v.btnSave.addActionListener(e -> {
            try {
                old.setName(v.txtName.getText());
                old.setRole(v.txtRole.getText());
                old.setPhone(v.txtPhone.getText());

                dao.update(old);
                JOptionPane.showMessageDialog(v, "Updated.");
                loadStaffs();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(v, "Update failed.");
            }
        });

        v.setVisible(true);
    }

    public void deleteStaff(int id) {
        if (id == -1) {
            JOptionPane.showMessageDialog(view, "Select a staff member first.");
            return;
        }

        try {
            dao.delete(id);
            JOptionPane.showMessageDialog(view, "Deleted.");
            loadStaffs();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Delete failed.");
        }
    }
}
