package edu.ptithcm.dao;

import edu.ptithcm.config.DBConnection;
import edu.ptithcm.model.Staff;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StaffDAO {

    public List<Staff> getAll() throws Exception {
        List<Staff> list = new ArrayList<>();
        String sql = "SELECT * FROM staff ORDER BY staff_id DESC";

        Connection conn = DBConnection.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            list.add(
                new Staff(
                    rs.getInt("staff_id"),
                    rs.getString("name"),
                    rs.getString("role"),
                    rs.getString("phone")
                )
            );
        }

        rs.close();
        st.close();
        conn.close();
        return list;
    }

    public void add(Staff s) throws Exception {
        String sql = "INSERT INTO staff(name, role, phone) VALUES (?,?,?)";

        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, s.getName());
        ps.setString(2, s.getRole());
        ps.setString(3, s.getPhone());

        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    public void update(Staff s) throws Exception {
        String sql =
            "UPDATE staff SET name=?, role=?, phone=? WHERE staff_id=?";

        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, s.getName());
        ps.setString(2, s.getRole());
        ps.setString(3, s.getPhone());
        ps.setInt(4, s.getStaffId());

        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    public void delete(int id) throws Exception {
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(
            "DELETE FROM staff WHERE staff_id=?"
        );

        ps.setInt(1, id);
        ps.executeUpdate();

        ps.close();
        conn.close();
    }
}
