package com.khambenh.models;

public class Doctor {
    private String id; // MABACSI
    private String name; // TenBacSi
    private String specialty; // ChuyenKhoa
    private String phone; // Sodienthoai
    private String email; // Email
    private String address; // Diachi
    private boolean active; // Hieuluc

    public Doctor() {}

    public Doctor(String id, String name, String specialty, String phone, String email, String address, boolean active) {
        this.id = id;
        this.name = name;
        this.specialty = specialty;
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.active = active;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSpecialty() { return specialty; }
    public void setSpecialty(String specialty) { this.specialty = specialty; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    @Override
    public String toString() {
        return "Doctor{id='" + id + "', name='" + name + "', specialty='" + specialty + "'}";
    }
}
