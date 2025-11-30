package edu.ptithcm.dao;

import edu.ptithcm.config.DBConnection;
import edu.ptithcm.model.Medicine;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MedicineDAO {

    public void add(Medicine m) throws Exception {
        String sql = "INSERT INTO medicine(name, type, stock) VALUES (?,?,?)";

        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, m.getName());
        ps.setString(2, m.getType());
        ps.setInt(3, m.getStock());

        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    public List<Medicine> getAll() throws Exception {
        List<Medicine> list = new ArrayList<>();
        String sql = "SELECT * FROM medicine ORDER BY medicine_id DESC";

        Connection conn = DBConnection.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            list.add(
                new Medicine(
                    rs.getInt("medicine_id"),
                    rs.getString("name"),
                    rs.getString("type"),
                    rs.getInt("stock")
                )
            );
        }

        rs.close();
        st.close();
        conn.close();
        return list;
    }

    public void update(Medicine m) throws Exception {
        String sql =
            "UPDATE medicine SET name=?, type=?, stock=? WHERE medicine_id=?";

        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, m.getName());
        ps.setString(2, m.getType());
        ps.setInt(3, m.getStock());
        ps.setInt(4, m.getMedicineId());

        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    public void delete(int id) throws Exception {
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(
            "DELETE FROM medicine WHERE medicine_id=?"
        );

        ps.setInt(1, id);
        ps.executeUpdate();

        ps.close();
        conn.close();
    }
}
