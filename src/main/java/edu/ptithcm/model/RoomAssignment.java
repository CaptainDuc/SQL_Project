package edu.ptithcm.model;

import java.sql.Date;
import java.sql.Timestamp;

public class RoomAssignment {

    private int assignmentId;
    private int roomId;
    private int staffId;
    private int patientId;
    private Timestamp assignmentDate;
    private Date endDate;

    public RoomAssignment() {}

    public RoomAssignment(
        int assignmentId,
        int roomId,
        int staffId,
        int patientId,
        Timestamp assignmentDate,
        Date endDate
    ) {
        this.assignmentId = assignmentId;
        this.roomId = roomId;
        this.staffId = staffId;
        this.patientId = patientId;
        this.assignmentDate = assignmentDate;
        this.endDate = endDate;
    }

    public int getAssignmentId() {
        return assignmentId;
    }

    public void setAssignmentId(int assignmentId) {
        this.assignmentId = assignmentId;
    }

    public int getRoomId() {
        return roomId;
    }

    public void setRoomId(int roomId) {
        this.roomId = roomId;
    }

    public int getStaffId() {
        return staffId;
    }

    public void setStaffId(int staffId) {
        this.staffId = staffId;
    }

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public Timestamp getAssignmentDate() {
        return assignmentDate;
    }

    public void setAssignmentDate(Timestamp assignmentDate) {
        this.assignmentDate = assignmentDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }
}
