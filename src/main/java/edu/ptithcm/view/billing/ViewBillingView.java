package edu.ptithcm.view.billing;

import edu.ptithcm.controller.BillingController;
import edu.ptithcm.model.Billing;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ViewBillingView extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    private JButton btnAdd, btnEdit, btnDelete, btnRefresh;

    private BillingController controller = new BillingController(this);

    public ViewBillingView() {
        setTitle("Billing Management");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout(10, 10));

        model = new DefaultTableModel(
            new String[] { "ID", "Patient ID", "Amount", "Status", "Date" },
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
            controller.openEdit(getSelectedId(), getSelectedBilling())
        );
        btnDelete.addActionListener(e ->
            controller.deleteBilling(getSelectedId())
        );
        btnRefresh.addActionListener(e -> controller.loadBills());

        controller.loadBills();
        setVisible(true);
    }

    public void loadTable(List<Billing> list) {
        model.setRowCount(0);
        for (Billing b : list) {
            model.addRow(
                new Object[] {
                    b.getBillId(),
                    b.getPatientId(),
                    b.getAmount(),
                    b.getStatus(),
                    b.getDate(),
                }
            );
        }
    }

    private int getSelectedId() {
        int row = table.getSelectedRow();
        if (row == -1) return -1;

        return Integer.parseInt(model.getValueAt(row, 0).toString());
    }

    private Billing getSelectedBilling() {
        int row = table.getSelectedRow();
        if (row == -1) return null;

        return new Billing(
            Integer.parseInt(model.getValueAt(row, 0).toString()),
            Integer.parseInt(model.getValueAt(row, 1).toString()),
            Double.parseDouble(model.getValueAt(row, 2).toString()),
            model.getValueAt(row, 3).toString(),
            java.sql.Date.valueOf(model.getValueAt(row, 4).toString())
        );
    }
}
