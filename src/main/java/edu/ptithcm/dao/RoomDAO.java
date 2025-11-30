package edu.ptithcm.dao;

import edu.ptithcm.config.DBConnection;
import edu.ptithcm.model.Room;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RoomDAO {

    public void add(Room r) throws Exception {
        String sql =
            "INSERT INTO rooms(room_number, room_type_id, capacity, status) VALUES (?,?,?,?)";

        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, r.getRoomNumber());
        ps.setInt(2, r.getRoomTypeId());
        ps.setInt(3, r.getCapacity());
        ps.setString(4, r.getStatus());

        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    public List<Room> getAll() throws Exception {
        List<Room> list = new ArrayList<>();
        String sql = "SELECT * FROM rooms ORDER BY room_id DESC";

        Connection conn = DBConnection.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            list.add(
                new Room(
                    rs.getInt("room_id"),
                    rs.getInt("room_number"),
                    rs.getInt("room_type_id"),
                    rs.getInt("capacity"),
                    rs.getString("status")
                )
            );
        }

        rs.close();
        st.close();
        conn.close();
        return list;
    }

    public void delete(int id) throws Exception {
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(
            "DELETE FROM rooms WHERE room_id=?"
        );

        ps.setInt(1, id);
        ps.executeUpdate();

        ps.close();
        conn.close();
    }
}
