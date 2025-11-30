package edu.ptithcm.view.medicine;

import edu.ptithcm.controller.MedicineController;
import edu.ptithcm.model.Medicine;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ViewMedicineView extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    private JButton btnAdd, btnEdit, btnDelete, btnRefresh;

    private MedicineController controller = new MedicineController(this);

    public ViewMedicineView() {
        setTitle("Medicine Management");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout(10, 10));

        model = new DefaultTableModel(
            new String[] { "ID", "Name", "Type", "Stock" },
            0
        );
        table = new JTable(model);

        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout());
        btnAdd = new JButton("Add");
        btnEdit = new JButton("Edit");
        btnDelete = new JButton("Delete");
        btnRefresh = new JButton("Refresh");

        bottom.add(btnAdd);
        bottom.add(btnEdit);
        bottom.add(btnDelete);
        bottom.add(btnRefresh);

        add(bottom, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> controller.openAdd());
        btnEdit.addActionListener(e ->
            controller.openEdit(getSelectedId(), getSelectedMedicine())
        );
        btnDelete.addActionListener(e ->
            controller.deleteMedicine(getSelectedId())
        );
        btnRefresh.addActionListener(e -> controller.loadMedicine());

        controller.loadMedicine();
        setVisible(true);
    }

    public void loadTable(List<Medicine> list) {
        model.setRowCount(0);
        for (Medicine m : list) {
            model.addRow(
                new Object[] {
                    m.getMedicineId(),
                    m.getName(),
                    m.getType(),
                    m.getStock(),
                }
            );
        }
    }

    private int getSelectedId() {
        int row = table.getSelectedRow();
        if (row == -1) return -1;

        return Integer.parseInt(model.getValueAt(row, 0).toString());
    }

    private Medicine getSelectedMedicine() {
        int row = table.getSelectedRow();
        if (row == -1) return null;

        return new Medicine(
            Integer.parseInt(model.getValueAt(row, 0).toString()),
            model.getValueAt(row, 1).toString(),
            model.getValueAt(row, 2).toString(),
            Integer.parseInt(model.getValueAt(row, 3).toString())
        );
    }
}
