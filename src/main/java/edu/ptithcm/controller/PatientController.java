package edu.ptithcm.controller;

import edu.ptithcm.dao.PatientDAO;
import edu.ptithcm.model.Patient;
import edu.ptithcm.view.patient.AddPatientView;
import edu.ptithcm.view.patient.EditPatientView;
import edu.ptithcm.view.patient.ViewPatientView;
import java.sql.Date;
import java.util.List;
import javax.swing.*;

public class PatientController {

    private final PatientDAO dao = new PatientDAO();
    private final ViewPatientView view;

    public PatientController(ViewPatientView view) {
        this.view = view;
    }

    public void loadPatients() {
        try {
            List<Patient> list = dao.getAll();
            view.loadTable(list);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Failed to load patients.");
        }
    }

    public void openAddPatient() {
        AddPatientView v = new AddPatientView();

        v.btnSave.addActionListener(e -> {
            try {
                Patient p = new Patient();
                p.setFirstName(v.txtFirstName.getText());
                p.setLastName(v.txtLastName.getText());
                p.setDob(Date.valueOf(v.txtDob.getText())); // YYYY-MM-DD
                p.setPhone(v.txtPhone.getText());
                p.setAddress(v.txtAddress.getText());

                dao.add(p);
                JOptionPane.showMessageDialog(v, "Patient added.");
                loadPatients();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(v, "Error adding patient.");
            }
        });

        v.setVisible(true);
    }

    public void openEditPatient(int id, Patient old) {
        if (id == -1) {
            JOptionPane.showMessageDialog(view, "Select a patient.");
            return;
        }

        EditPatientView v = new EditPatientView(old);

        v.btnSave.addActionListener(e -> {
            try {
                old.setFirstName(v.txtFirstName.getText());
                old.setLastName(v.txtLastName.getText());
                old.setDob(Date.valueOf(v.txtDob.getText()));
                old.setPhone(v.txtPhone.getText());
                old.setAddress(v.txtAddress.getText());

                dao.update(old);
                JOptionPane.showMessageDialog(v, "Updated.");
                loadPatients();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(v, "Update failed.");
            }
        });

        v.setVisible(true);
    }

    public void deletePatient(int id) {
        if (id == -1) {
            JOptionPane.showMessageDialog(view, "Select a patient first.");
            return;
        }

        try {
            dao.delete(id);
            JOptionPane.showMessageDialog(view, "Deleted.");
            loadPatients();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Delete failed.");
        }
    }
}
