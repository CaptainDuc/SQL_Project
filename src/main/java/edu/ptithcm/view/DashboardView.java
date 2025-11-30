package edu.ptithcm.view;

import edu.ptithcm.view.appointment.ViewAppointmentView;
import edu.ptithcm.view.billing.ViewBillingView;
import edu.ptithcm.view.department.ViewDepartmentView;
import edu.ptithcm.view.doctor.ViewDoctorView;
import edu.ptithcm.view.medicine.ViewMedicineView;
import edu.ptithcm.view.patient.ViewPatientView;
import edu.ptithcm.view.prescription.ViewPrescriptionView;
import edu.ptithcm.view.room.ViewRoomView;
import edu.ptithcm.view.staff.ViewStaffView;
import java.awt.*;
import javax.swing.*;

public class DashboardView extends JFrame {

    public DashboardView() {
        setTitle("Hospital Management Dashboard");
        setSize(400, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(0, 1, 10, 10));

        JButton btnPatient = new JButton("Manage Patients");
        JButton btnDoctor = new JButton("Manage Doctors");
        JButton btnMedicine = new JButton("Manage Medicines");
        JButton btnAppointment = new JButton("Manage Appointments");
        JButton btnBilling = new JButton("Manage Billing");
        JButton btnPrescription = new JButton("Manage Prescriptions");
        JButton btnStaff = new JButton("Manage Staff");
        JButton btnDepartment = new JButton("Manage Departments");
        JButton btnRoom = new JButton("Manage Rooms");

        panel.add(btnPatient);
        panel.add(btnDoctor);
        panel.add(btnMedicine);
        panel.add(btnAppointment);
        panel.add(btnBilling);
        panel.add(btnPrescription);
        panel.add(btnStaff);
        panel.add(btnDepartment);
        panel.add(btnRoom);

        add(panel);

        // ===== BUTTON ACTIONS =====
        btnPatient.addActionListener(e ->
            new ViewPatientView().setVisible(true)
        );
        btnDoctor.addActionListener(e -> new ViewDoctorView().setVisible(true));
        btnMedicine.addActionListener(e ->
            new ViewMedicineView().setVisible(true)
        );
        btnAppointment.addActionListener(e ->
            new ViewAppointmentView().setVisible(true)
        );
        btnBilling.addActionListener(e ->
            new ViewBillingView().setVisible(true)
        );
        btnPrescription.addActionListener(e ->
            new ViewPrescriptionView().setVisible(true)
        );
        btnStaff.addActionListener(e -> new ViewStaffView().setVisible(true));
        btnDepartment.addActionListener(e ->
            new ViewDepartmentView().setVisible(true)
        );
        btnRoom.addActionListener(e -> new ViewRoomView().setVisible(true));
    }
}
