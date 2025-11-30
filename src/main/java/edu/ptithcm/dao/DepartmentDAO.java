package edu.ptithcm.dao;

import edu.ptithcm.config.DBConnection;
import edu.ptithcm.model.Department;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DepartmentDAO {

    public void add(Department d) throws Exception {
        String sql = "INSERT INTO departments(name, location) VALUES (?,?)";

        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, d.getName());
        ps.setString(2, d.getLocation());

        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    public List<Department> getAll() throws Exception {
        List<Department> list = new ArrayList<>();
        String sql = "SELECT * FROM departments ORDER BY department_id DESC";

        Connection conn = DBConnection.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            list.add(
                new Department(
                    rs.getInt("department_id"),
                    rs.getString("name"),
                    rs.getString("location")
                )
            );
        }

        rs.close();
        st.close();
        conn.close();
        return list;
    }

    public void update(Department d) throws Exception {
        String sql =
            "UPDATE departments SET name=?, location=? WHERE department_id=?";

        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, d.getName());
        ps.setString(2, d.getLocation());
        ps.setInt(3, d.getDepartmentId());

        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    public void delete(int id) throws Exception {
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(
            "DELETE FROM departments WHERE department_id=?"
        );

        ps.setInt(1, id);
        ps.executeUpdate();

        ps.close();
        conn.close();
    }
}
