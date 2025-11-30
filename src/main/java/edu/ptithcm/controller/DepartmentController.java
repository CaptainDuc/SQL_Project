package edu.ptithcm.controller;

import edu.ptithcm.dao.DepartmentDAO;
import edu.ptithcm.model.Department;
import edu.ptithcm.view.department.AddDepartmentView;
import edu.ptithcm.view.department.EditDepartmentView;
import edu.ptithcm.view.department.ViewDepartmentView;
import java.util.List;
import javax.swing.*;

public class DepartmentController {

    private final DepartmentDAO dao = new DepartmentDAO();
    private final ViewDepartmentView view;

    public DepartmentController(ViewDepartmentView view) {
        this.view = view;
    }

    public void loadDepartments() {
        try {
            List<Department> list = dao.getAll();
            view.loadTable(list);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Failed to load departments.");
        }
    }

    public void openAdd() {
        AddDepartmentView v = new AddDepartmentView();

        v.btnSave.addActionListener(e -> {
            try {
                Department d = new Department();
                d.setName(v.txtName.getText());
                d.setLocation(v.txtLocation.getText());

                dao.add(d);
                JOptionPane.showMessageDialog(v, "Department added.");
                loadDepartments();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(v, "Error adding department.");
            }
        });

        v.setVisible(true);
    }

    public void openEdit(int id, Department old) {
        if (id == -1) {
            JOptionPane.showMessageDialog(view, "Select a department.");
            return;
        }

        EditDepartmentView v = new EditDepartmentView(old);

        v.btnSave.addActionListener(e -> {
            try {
                old.setName(v.txtName.getText());
                old.setLocation(v.txtLocation.getText());

                dao.update(old);
                JOptionPane.showMessageDialog(v, "Updated.");
                loadDepartments();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(v, "Update failed.");
            }
        });

        v.setVisible(true);
    }

    public void deleteDepartment(int id) {
        if (id == -1) {
            JOptionPane.showMessageDialog(view, "Select a department first.");
            return;
        }

        try {
            dao.delete(id);
            JOptionPane.showMessageDialog(view, "Deleted.");
            loadDepartments();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Delete failed.");
        }
    }
}
