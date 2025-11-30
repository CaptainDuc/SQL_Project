package edu.ptithcm.dao;

import edu.ptithcm.config.DBConnection;
import edu.ptithcm.model.Billing;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BillingDAO {

    public void add(Billing b) throws Exception {
        String sql =
            "INSERT INTO billing(patient_id, amount, status, date) VALUES (?,?,?,?)";

        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, b.getPatientId());
        ps.setDouble(2, b.getAmount());
        ps.setString(3, b.getStatus());
        ps.setDate(4, b.getDate());

        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    public List<Billing> getAll() throws Exception {
        List<Billing> list = new ArrayList<>();
        String sql = "SELECT * FROM billing ORDER BY bill_id DESC";

        Connection conn = DBConnection.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            list.add(
                new Billing(
                    rs.getInt("bill_id"),
                    rs.getInt("patient_id"),
                    rs.getDouble("amount"),
                    rs.getString("status"),
                    rs.getDate("date")
                )
            );
        }

        rs.close();
        st.close();
        conn.close();

        return list;
    }

    public void update(Billing b) throws Exception {
        String sql =
            "UPDATE billing SET patient_id=?, amount=?, status=?, date=? WHERE bill_id=?";

        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, b.getPatientId());
        ps.setDouble(2, b.getAmount());
        ps.setString(3, b.getStatus());
        ps.setDate(4, b.getDate());
        ps.setInt(5, b.getBillId());

        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    public void delete(int id) throws Exception {
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(
            "DELETE FROM billing WHERE bill_id=?"
        );

        ps.setInt(1, id);
        ps.executeUpdate();

        ps.close();
        conn.close();
    }
}
