package com.khambenh.models;

public class PrescriptionDetail {
    private int id;
    private String prescriptionId;
    private String medicineId;
    private String medicineName;
    private int quantity;
    private String unit;
    private String usage;

    public PrescriptionDetail() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getPrescriptionId() { return prescriptionId; }
    public void setPrescriptionId(String prescriptionId) { this.prescriptionId = prescriptionId; }
    public String getMedicineId() { return medicineId; }
    public void setMedicineId(String medicineId) { this.medicineId = medicineId; }
    public String getMedicineName() { return medicineName; }
    public void setMedicineName(String medicineName) { this.medicineName = medicineName; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }
    public String getUsage() { return usage; }
    public void setUsage(String usage) { this.usage = usage; }
}
