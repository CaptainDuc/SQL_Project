package edu.ptithcm.dao;

import edu.ptithcm.config.DBConnection;
import edu.ptithcm.model.Patient;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PatientDAO {

    public void add(Patient p) throws Exception {
        String sql =
            "INSERT INTO patients(first_name, last_name, dob, phone, address) VALUES (?,?,?,?,?)";

        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, p.getFirstName());
        ps.setString(2, p.getLastName());
        ps.setDate(3, p.getDob());
        ps.setString(4, p.getPhone());
        ps.setString(5, p.getAddress());

        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    public List<Patient> getAll() throws Exception {
        List<Patient> list = new ArrayList<>();
        String sql = "SELECT * FROM patients ORDER BY patient_id DESC";

        Connection conn = DBConnection.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            list.add(
                new Patient(
                    rs.getInt("patient_id"),
                    rs.getString("first_name"),
                    rs.getString("last_name"),
                    rs.getDate("dob"),
                    rs.getString("phone"),
                    rs.getString("address")
                )
            );
        }

        rs.close();
        st.close();
        conn.close();
        return list;
    }

    public void update(Patient p) throws Exception {
        String sql =
            "UPDATE patients SET first_name=?, last_name=?, dob=?, phone=?, address=? WHERE patient_id=?";

        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, p.getFirstName());
        ps.setString(2, p.getLastName());
        ps.setDate(3, p.getDob());
        ps.setString(4, p.getPhone());
        ps.setString(5, p.getAddress());
        ps.setInt(6, p.getPatientId());

        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    public void delete(int id) throws Exception {
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(
            "DELETE FROM patients WHERE patient_id=?"
        );

        ps.setInt(1, id);
        ps.executeUpdate();

        ps.close();
        conn.close();
    }
}
