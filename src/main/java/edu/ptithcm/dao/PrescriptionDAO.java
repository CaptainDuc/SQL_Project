package edu.ptithcm.dao;

import edu.ptithcm.config.DBConnection;
import edu.ptithcm.model.Prescription;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PrescriptionDAO {

    public void add(Prescription p) throws Exception {
        String sql =
            "INSERT INTO prescription(patient_id, doctor_id, medicine_id, dosage, date) VALUES (?,?,?,?,?)";

        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, p.getPatientId());
        ps.setInt(2, p.getDoctorId());
        ps.setInt(3, p.getMedicineId());
        ps.setString(4, p.getDosage());
        ps.setDate(5, p.getDate());

        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    public List<Prescription> getAll() throws Exception {
        List<Prescription> list = new ArrayList<>();
        String sql = "SELECT * FROM prescription ORDER BY prescription_id DESC";

        Connection conn = DBConnection.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            list.add(
                new Prescription(
                    rs.getInt("prescription_id"),
                    rs.getInt("patient_id"),
                    rs.getInt("doctor_id"),
                    rs.getInt("medicine_id"),
                    rs.getString("dosage"),
                    rs.getDate("date")
                )
            );
        }

        rs.close();
        st.close();
        conn.close();

        return list;
    }

    public void update(Prescription p) throws Exception {
        String sql =
            "UPDATE prescription SET patient_id=?, doctor_id=?, medicine_id=?, dosage=?, date=? WHERE prescription_id=?";

        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, p.getPatientId());
        ps.setInt(2, p.getDoctorId());
        ps.setInt(3, p.getMedicineId());
        ps.setString(4, p.getDosage());
        ps.setDate(5, p.getDate());
        ps.setInt(6, p.getPrescriptionId());

        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    public void delete(int id) throws Exception {
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(
            "DELETE FROM prescription WHERE prescription_id=?"
        );

        ps.setInt(1, id);
        ps.executeUpdate();

        ps.close();
        conn.close();
    }
}
