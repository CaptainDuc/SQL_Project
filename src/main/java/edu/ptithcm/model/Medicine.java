package edu.ptithcm.model;

public class Medicine {

    private int medicineId;
    private String name;
    private String type;
    private int stock;

    public Medicine() {}

    public Medicine(int medicineId, String name, String type, int stock) {
        this.medicineId = medicineId;
        this.name = name;
        this.type = type;
        this.stock = stock;
    }

    public int getMedicineId() {
        return medicineId;
    }

    public void setMedicineId(int medicineId) {
        this.medicineId = medicineId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
}
