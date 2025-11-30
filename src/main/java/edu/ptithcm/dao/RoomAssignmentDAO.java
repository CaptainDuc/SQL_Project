package edu.ptithcm.dao;

import edu.ptithcm.config.DBConnection;
import edu.ptithcm.model.RoomAssignment;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RoomAssignmentDAO {

    public void add(RoomAssignment ra) throws Exception {
        String sql =
            "INSERT INTO room_assignments(room_id, staff_id, patient_id, end_date) VALUES (?,?,?,?)";

        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, ra.getRoomId());
        ps.setInt(2, ra.getStaffId());
        ps.setInt(3, ra.getPatientId());
        ps.setDate(4, ra.getEndDate());

        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    public List<RoomAssignment> getAll() throws Exception {
        List<RoomAssignment> list = new ArrayList<>();
        String sql =
            "SELECT * FROM room_assignments ORDER BY assignment_id DESC";

        Connection conn = DBConnection.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            list.add(
                new RoomAssignment(
                    rs.getInt("assignment_id"),
                    rs.getInt("room_id"),
                    rs.getInt("staff_id"),
                    rs.getInt("patient_id"),
                    rs.getTimestamp("assignment_date"),
                    rs.getDate("end_date")
                )
            );
        }

        rs.close();
        st.close();
        conn.close();
        return list;
    }
}
