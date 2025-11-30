package edu.ptithcm.controller;

import edu.ptithcm.dao.MedicineDAO;
import edu.ptithcm.model.Medicine;
import edu.ptithcm.view.medicine.AddMedicineView;
import edu.ptithcm.view.medicine.EditMedicineView;
import edu.ptithcm.view.medicine.ViewMedicineView;
import java.util.List;
import javax.swing.*;

public class MedicineController {

    private final MedicineDAO dao = new MedicineDAO();
    private final ViewMedicineView view;

    public MedicineController(ViewMedicineView view) {
        this.view = view;
    }

    public void loadMedicine() {
        try {
            List<Medicine> list = dao.getAll();
            view.loadTable(list);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                view,
                "Failed to load medicine list."
            );
        }
    }

    public void openAdd() {
        AddMedicineView v = new AddMedicineView();

        v.btnSave.addActionListener(e -> {
            try {
                Medicine m = new Medicine();
                m.setName(v.txtName.getText());
                m.setType(v.txtType.getText());
                m.setStock(Integer.parseInt(v.txtStock.getText()));

                dao.add(m);
                JOptionPane.showMessageDialog(v, "Medicine added.");
                loadMedicine();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(v, "Error adding medicine.");
            }
        });

        v.setVisible(true);
    }

    public void openEdit(int id, Medicine old) {
        if (id == -1) {
            JOptionPane.showMessageDialog(view, "Select a medicine first.");
            return;
        }

        EditMedicineView v = new EditMedicineView(old);

        v.btnSave.addActionListener(e -> {
            try {
                old.setName(v.txtName.getText());
                old.setType(v.txtType.getText());
                old.setStock(Integer.parseInt(v.txtStock.getText()));

                dao.update(old);
                JOptionPane.showMessageDialog(v, "Updated.");
                loadMedicine();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(v, "Failed to update.");
            }
        });

        v.setVisible(true);
    }

    public void deleteMedicine(int id) {
        if (id == -1) {
            JOptionPane.showMessageDialog(view, "Select a medicine first.");
            return;
        }

        try {
            dao.delete(id);
            JOptionPane.showMessageDialog(view, "Deleted.");
            loadMedicine();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Delete failed.");
        }
    }
}
