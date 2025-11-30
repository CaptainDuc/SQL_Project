package edu.ptithcm.dao;

import edu.ptithcm.config.DBConnection;
import edu.ptithcm.model.MedicalRecord;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MedicalRecordDAO {

    public void add(MedicalRecord r) throws Exception {
        String sql =
            "INSERT INTO medical_record(patient_id, doctor_id, diagnosis, treatment, date) VALUES (?,?,?,?,?)";

        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, r.getPatientId());
        ps.setInt(2, r.getDoctorId());
        ps.setString(3, r.getDiagnosis());
        ps.setString(4, r.getTreatment());
        ps.setDate(5, r.getDate());

        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    public List<MedicalRecord> getAll() throws Exception {
        List<MedicalRecord> list = new ArrayList<>();
        String sql = "SELECT * FROM medical_record ORDER BY record_id DESC";

        Connection conn = DBConnection.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            list.add(
                new MedicalRecord(
                    rs.getInt("record_id"),
                    rs.getInt("patient_id"),
                    rs.getInt("doctor_id"),
                    rs.getString("diagnosis"),
                    rs.getString("treatment"),
                    rs.getDate("date")
                )
            );
        }

        rs.close();
        st.close();
        conn.close();

        return list;
    }

    public void update(MedicalRecord r) throws Exception {
        String sql =
            "UPDATE medical_record SET patient_id=?, doctor_id=?, diagnosis=?, treatment=?, date=? WHERE record_id=?";

        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, r.getPatientId());
        ps.setInt(2, r.getDoctorId());
        ps.setString(3, r.getDiagnosis());
        ps.setString(4, r.getTreatment());
        ps.setDate(5, r.getDate());
        ps.setInt(6, r.getRecordId());

        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    public void delete(int id) throws Exception {
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(
            "DELETE FROM medical_record WHERE record_id=?"
        );

        ps.setInt(1, id);
        ps.executeUpdate();

        ps.close();
        conn.close();
    }
}
