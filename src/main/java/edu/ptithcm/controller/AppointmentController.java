package edu.ptithcm.controller;

import edu.ptithcm.dao.AppointmentDAO;
import edu.ptithcm.model.Appointment;
import edu.ptithcm.view.appointment.AddAppointmentView;
import edu.ptithcm.view.appointment.EditAppointmentView;
import edu.ptithcm.view.appointment.ViewAppointmentView;
import java.sql.Date;
import java.sql.Time;
import java.util.List;
import javax.swing.*;

public class AppointmentController {

    private final AppointmentDAO dao = new AppointmentDAO();
    private final ViewAppointmentView view;

    public AppointmentController(ViewAppointmentView view) {
        this.view = view;
    }

    public void loadAppointments() {
        try {
            List<Appointment> list = dao.getAll();
            view.loadTable(list);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Failed to load appointments.");
        }
    }

    public void openAdd() {
        AddAppointmentView v = new AddAppointmentView();

        v.btnSave.addActionListener(e -> {
            try {
                Appointment a = new Appointment();
                a.setPatientId(Integer.parseInt(v.txtPatientId.getText()));
                a.setDoctorId(Integer.parseInt(v.txtDoctorId.getText()));
                a.setDate(Date.valueOf(v.txtDate.getText())); // YYYY-MM-DD
                a.setTime(Time.valueOf(v.txtTime.getText())); // HH:MM:SS
                a.setStatus(v.txtStatus.getText());

                dao.add(a);
                JOptionPane.showMessageDialog(v, "Appointment created.");
                loadAppointments();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(v, "Error creating appointment.");
            }
        });

        v.setVisible(true);
    }

    public void openEdit(int id, Appointment old) {
        if (id == -1) {
            JOptionPane.showMessageDialog(
                view,
                "Please select an appointment."
            );
            return;
        }

        EditAppointmentView v = new EditAppointmentView(old);

        v.btnSave.addActionListener(e -> {
            try {
                old.setPatientId(Integer.parseInt(v.txtPatientId.getText()));
                old.setDoctorId(Integer.parseInt(v.txtDoctorId.getText()));
                old.setDate(Date.valueOf(v.txtDate.getText()));
                old.setTime(Time.valueOf(v.txtTime.getText()));
                old.setStatus(v.txtStatus.getText());

                dao.update(old);
                JOptionPane.showMessageDialog(v, "Updated.");
                loadAppointments();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(v, "Update failed.");
            }
        });

        v.setVisible(true);
    }

    public void deleteAppointment(int id) {
        if (id == -1) {
            JOptionPane.showMessageDialog(view, "Select an appointment first.");
            return;
        }

        try {
            dao.delete(id);
            JOptionPane.showMessageDialog(view, "Deleted.");
            loadAppointments();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Delete failed.");
        }
    }
}
