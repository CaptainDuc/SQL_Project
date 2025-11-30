package edu.ptithcm.controller;

import edu.ptithcm.dao.DoctorDAO;
import edu.ptithcm.model.Doctor;
import edu.ptithcm.view.doctor.AddDoctorView;
import edu.ptithcm.view.doctor.EditDoctorView;
import edu.ptithcm.view.doctor.ViewDoctorView;
import java.util.List;
import javax.swing.*;

public class DoctorController {

    private final DoctorDAO dao = new DoctorDAO();
    private final ViewDoctorView view;

    public DoctorController(ViewDoctorView view) {
        this.view = view;
    }

    public void loadDoctors() {
        try {
            List<Doctor> doctors = dao.getAll();
            view.loadTable(doctors);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Failed to load doctors.");
        }
    }

    public void openAddDoctor() {
        AddDoctorView v = new AddDoctorView();

        v.btnSave.addActionListener(e -> {
            try {
                Doctor d = new Doctor();
                d.setFirstName(v.txtFirstName.getText());
                d.setLastName(v.txtLastName.getText());
                d.setSpecialty(v.txtSpecialty.getText());
                d.setPhone(v.txtPhone.getText());

                dao.add(d);
                JOptionPane.showMessageDialog(v, "Doctor added.");

                loadDoctors();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(v, "Error adding doctor.");
            }
        });

        v.setVisible(true);
    }

    public void openEditDoctor(int id, Doctor old) {
        if (id == -1) {
            JOptionPane.showMessageDialog(view, "Please select a doctor.");
            return;
        }

        EditDoctorView v = new EditDoctorView(old);

        v.btnSave.addActionListener(e -> {
            try {
                old.setFirstName(v.txtFirstName.getText());
                old.setLastName(v.txtLastName.getText());
                old.setSpecialty(v.txtSpecialty.getText());
                old.setPhone(v.txtPhone.getText());

                dao.update(old);
                JOptionPane.showMessageDialog(v, "Updated.");

                loadDoctors();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(v, "Error updating doctor.");
            }
        });

        v.setVisible(true);
    }

    public void deleteDoctor(int id) {
        if (id == -1) {
            JOptionPane.showMessageDialog(view, "Select a doctor first.");
            return;
        }

        try {
            dao.delete(id);
            JOptionPane.showMessageDialog(view, "Deleted.");
            loadDoctors();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Delete failed.");
        }
    }
}
