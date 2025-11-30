package edu.ptithcm.dao;

import edu.ptithcm.config.DBConnection;
import edu.ptithcm.model.Doctor;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DoctorDAO {

    public void add(Doctor d) throws Exception {
        String sql =
            "INSERT INTO doctors(first_name, last_name, specialty, phone) VALUES (?,?,?,?)";

        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, d.getFirstName());
        ps.setString(2, d.getLastName());
        ps.setString(3, d.getSpecialty());
        ps.setString(4, d.getPhone());

        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    public List<Doctor> getAll() throws Exception {
        List<Doctor> list = new ArrayList<>();
        String sql = "SELECT * FROM doctors ORDER BY doctor_id DESC";

        Connection conn = DBConnection.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            list.add(
                new Doctor(
                    rs.getInt("doctor_id"),
                    rs.getString("first_name"),
                    rs.getString("last_name"),
                    rs.getString("specialty"),
                    rs.getString("phone")
                )
            );
        }

        rs.close();
        st.close();
        conn.close();
        return list;
    }

    public void update(Doctor d) throws Exception {
        String sql =
            "UPDATE doctors SET first_name=?, last_name=?, specialty=?, phone=? WHERE doctor_id=?";

        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, d.getFirstName());
        ps.setString(2, d.getLastName());
        ps.setString(3, d.getSpecialty());
        ps.setString(4, d.getPhone());
        ps.setInt(5, d.getDoctorId());

        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    public void delete(int id) throws Exception {
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(
            "DELETE FROM doctors WHERE doctor_id=?"
        );

        ps.setInt(1, id);
        ps.executeUpdate();

        ps.close();
        conn.close();
    }
}
