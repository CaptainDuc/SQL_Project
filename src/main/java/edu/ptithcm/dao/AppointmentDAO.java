package edu.ptithcm.dao;

import edu.ptithcm.config.DBConnection;
import edu.ptithcm.model.Appointment;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AppointmentDAO {

    public void add(Appointment a) throws Exception {
        String sql =
            "INSERT INTO appointments(patient_id, doctor_id, date, time, status) VALUES (?,?,?,?,?)";

        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, a.getPatientId());
        ps.setInt(2, a.getDoctorId());
        ps.setDate(3, a.getDate());
        ps.setTime(4, a.getTime());
        ps.setString(5, a.getStatus());

        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    public List<Appointment> getAll() throws Exception {
        List<Appointment> list = new ArrayList<>();
        String sql = "SELECT * FROM appointments ORDER BY appointment_id DESC";

        Connection conn = DBConnection.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            list.add(
                new Appointment(
                    rs.getInt("appointment_id"),
                    rs.getInt("patient_id"),
                    rs.getInt("doctor_id"),
                    rs.getDate("date"),
                    rs.getTime("time"),
                    rs.getString("status")
                )
            );
        }

        rs.close();
        st.close();
        conn.close();

        return list;
    }

    public void update(Appointment a) throws Exception {
        String sql =
            "UPDATE appointments SET patient_id=?, doctor_id=?, date=?, time=?, status=? WHERE appointment_id=?";

        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, a.getPatientId());
        ps.setInt(2, a.getDoctorId());
        ps.setDate(3, a.getDate());
        ps.setTime(4, a.getTime());
        ps.setString(5, a.getStatus());
        ps.setInt(6, a.getAppointmentId());

        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    public void delete(int id) throws Exception {
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(
            "DELETE FROM appointments WHERE appointment_id=?"
        );

        ps.setInt(1, id);
        ps.executeUpdate();

        ps.close();
        conn.close();
    }
}
