package edu.ptithcm.model;

import java.sql.Date;

public class Billing {

    private int billId;
    private int patientId;
    private double amount;
    private String status;
    private Date date;

    public Billing() {}

    public Billing(
        int billId,
        int patientId,
        double amount,
        String status,
        Date date
    ) {
        this.billId = billId;
        this.patientId = patientId;
        this.amount = amount;
        this.status = status;
        this.date = date;
    }

    public int getBillId() {
        return billId;
    }

    public void setBillId(int billId) {
        this.billId = billId;
    }

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }
}
