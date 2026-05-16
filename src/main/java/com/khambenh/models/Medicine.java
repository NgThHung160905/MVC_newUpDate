package com.khambenh.models;

public class Medicine {
    private String id; // MaThuoc
    private String name; // TenThuoc
    private String unit; // Donvitinh
    private double price; // GiaThuoc
    private boolean active; // Hieuluc
    private String note; // GhiChu
    
    public Medicine() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
}
