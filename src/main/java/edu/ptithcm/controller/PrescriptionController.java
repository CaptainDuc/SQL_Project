package edu.ptithcm.controller;

import edu.ptithcm.dao.PrescriptionDAO;
import edu.ptithcm.model.Prescription;
import edu.ptithcm.view.prescription.AddPrescriptionView;
import edu.ptithcm.view.prescription.EditPrescriptionView;
import edu.ptithcm.view.prescription.ViewPrescriptionView;
import java.sql.Date;
import java.util.List;
import javax.swing.*;

public class PrescriptionController {

    private final PrescriptionDAO dao = new PrescriptionDAO();
    private final ViewPrescriptionView view;

    public PrescriptionController(ViewPrescriptionView view) {
        this.view = view;
    }

    public void loadPrescriptions() {
        try {
            List<Prescription> list = dao.getAll();
            view.loadTable(list);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                view,
                "Failed to load prescriptions."
            );
        }
    }

    public void openAdd() {
        AddPrescriptionView v = new AddPrescriptionView();

        v.btnSave.addActionListener(e -> {
            try {
                Prescription p = new Prescription();
                p.setPatientId(Integer.parseInt(v.txtPatientId.getText()));
                p.setDoctorId(Integer.parseInt(v.txtDoctorId.getText()));
                p.setMedicineId(Integer.parseInt(v.txtMedicineId.getText()));
                p.setDosage(v.txtDosage.getText());
                p.setDate(Date.valueOf(v.txtDate.getText()));

                dao.add(p);
                JOptionPane.showMessageDialog(v, "Prescription added.");
                loadPrescriptions();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(v, "Error adding prescription.");
            }
        });

        v.setVisible(true);
    }

    public void openEdit(int id, Prescription old) {
        if (id == -1) {
            JOptionPane.showMessageDialog(view, "Select a prescription.");
            return;
        }

        EditPrescriptionView v = new EditPrescriptionView(old);

        v.btnSave.addActionListener(e -> {
            try {
                old.setPatientId(Integer.parseInt(v.txtPatientId.getText()));
                old.setDoctorId(Integer.parseInt(v.txtDoctorId.getText()));
                old.setMedicineId(Integer.parseInt(v.txtMedicineId.getText()));
                old.setDosage(v.txtDosage.getText());
                old.setDate(Date.valueOf(v.txtDate.getText()));

                dao.update(old);
                JOptionPane.showMessageDialog(v, "Updated.");
                loadPrescriptions();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(v, "Update failed.");
            }
        });

        v.setVisible(true);
    }

    public void deletePrescription(int id) {
        if (id == -1) {
            JOptionPane.showMessageDialog(view, "Select a prescription first.");
            return;
        }

        try {
            dao.delete(id);
            JOptionPane.showMessageDialog(view, "Deleted.");
            loadPrescriptions();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Delete failed.");
        }
    }
}
