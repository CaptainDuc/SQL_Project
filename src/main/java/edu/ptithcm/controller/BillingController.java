package edu.ptithcm.controller;

import edu.ptithcm.dao.BillingDAO;
import edu.ptithcm.model.Billing;
import edu.ptithcm.view.billing.AddBillingView;
import edu.ptithcm.view.billing.EditBillingView;
import edu.ptithcm.view.billing.ViewBillingView;
import java.sql.Date;
import java.util.List;
import javax.swing.*;

public class BillingController {

    private final BillingDAO dao = new BillingDAO();
    private final ViewBillingView view;

    public BillingController(ViewBillingView view) {
        this.view = view;
    }

    public void loadBills() {
        try {
            List<Billing> list = dao.getAll();
            view.loadTable(list);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Failed to load billing list.");
        }
    }

    public void openAdd() {
        AddBillingView v = new AddBillingView();

        v.btnSave.addActionListener(e -> {
            try {
                Billing b = new Billing();
                b.setPatientId(Integer.parseInt(v.txtPatientId.getText()));
                b.setAmount(Double.parseDouble(v.txtAmount.getText()));
                b.setStatus(v.txtStatus.getText());
                b.setDate(Date.valueOf(v.txtDate.getText()));

                dao.add(b);
                JOptionPane.showMessageDialog(v, "Billing record added.");
                loadBills();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                    v,
                    "Error adding billing record."
                );
            }
        });

        v.setVisible(true);
    }

    public void openEdit(int id, Billing old) {
        if (id == -1) {
            JOptionPane.showMessageDialog(view, "Select a billing record.");
            return;
        }

        EditBillingView v = new EditBillingView(old);

        v.btnSave.addActionListener(e -> {
            try {
                old.setPatientId(Integer.parseInt(v.txtPatientId.getText()));
                old.setAmount(Double.parseDouble(v.txtAmount.getText()));
                old.setStatus(v.txtStatus.getText());
                old.setDate(Date.valueOf(v.txtDate.getText()));

                dao.update(old);
                JOptionPane.showMessageDialog(v, "Updated.");
                loadBills();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(v, "Update failed.");
            }
        });

        v.setVisible(true);
    }

    public void deleteBilling(int id) {
        if (id == -1) {
            JOptionPane.showMessageDialog(view, "Select a bill first.");
            return;
        }

        try {
            dao.delete(id);
            JOptionPane.showMessageDialog(view, "Deleted.");
            loadBills();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Delete failed.");
        }
    }
}
