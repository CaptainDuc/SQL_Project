package edu.ptithcm.controller;

import edu.ptithcm.dao.MedicalRecordDAO;
import edu.ptithcm.model.MedicalRecord;
import edu.ptithcm.view.medical_record.AddMedicalRecordView;
import edu.ptithcm.view.medical_record.EditMedicalRecordView;
import edu.ptithcm.view.medical_record.ViewMedicalRecordView;
import java.sql.Date;
import java.util.List;
import javax.swing.*;

public class MedicalRecordController {

    private final MedicalRecordDAO dao = new MedicalRecordDAO();
    private final ViewMedicalRecordView view;

    public MedicalRecordController(ViewMedicalRecordView view) {
        this.view = view;
    }

    public void loadMedicalRecords() {
        try {
            List<MedicalRecord> list = dao.getAll();
            view.loadTable(list);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                view,
                "Failed to load medical records."
            );
        }
    }

    public void openAdd() {
        AddMedicalRecordView v = new AddMedicalRecordView();

        v.btnSave.addActionListener(e -> {
            try {
                MedicalRecord r = new MedicalRecord();
                r.setPatientId(Integer.parseInt(v.txtPatientId.getText()));
                r.setDoctorId(Integer.parseInt(v.txtDoctorId.getText()));
                r.setDiagnosis(v.txtDiagnosis.getText());
                r.setTreatment(v.txtTreatment.getText());
                r.setDate(Date.valueOf(v.txtDate.getText()));

                dao.add(r);
                JOptionPane.showMessageDialog(v, "Medical record added.");
                loadMedicalRecords();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                    v,
                    "Error adding medical record."
                );
            }
        });

        v.setVisible(true);
    }

    public void openEdit(int id, MedicalRecord old) {
        if (id == -1) {
            JOptionPane.showMessageDialog(view, "Select a medical record.");
            return;
        }

        EditMedicalRecordView v = new EditMedicalRecordView(old);

        v.btnSave.addActionListener(e -> {
            try {
                old.setPatientId(Integer.parseInt(v.txtPatientId.getText()));
                old.setDoctorId(Integer.parseInt(v.txtDoctorId.getText()));
                old.setDiagnosis(v.txtDiagnosis.getText());
                old.setTreatment(v.txtTreatment.getText());
                old.setDate(Date.valueOf(v.txtDate.getText()));

                dao.update(old);
                JOptionPane.showMessageDialog(v, "Updated.");
                loadMedicalRecords();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(v, "Update failed.");
            }
        });

        v.setVisible(true);
    }

    public void deleteMedicalRecord(int id) {
        if (id == -1) {
            JOptionPane.showMessageDialog(
                view,
                "Select a medical record first."
            );
            return;
        }

        try {
            dao.delete(id);
            JOptionPane.showMessageDialog(view, "Deleted.");
            loadMedicalRecords();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Delete failed.");
        }
    }
}
