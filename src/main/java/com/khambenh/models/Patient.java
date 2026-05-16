package com.khambenh.models;

import java.util.Date;

public class Patient {
    private String id; // Mabenhnhan
    private String name; // Tenbenhnhan
    private String gender; // Gioitinh
    private Date dob; // Ngaysinh (java.util.Date or java.sql.Date)
    private String address; // Diachi
    private String phone; // Sodienthoai
    private String cccd; // CCCD
    private String email; // Email
    private Date createdAt; // Ngaytao
    private boolean active; // Hieuluc

    public Patient() {}

    public Patient(String id, String name, String gender, Date dob, String address, String phone, String cccd, String email, Date createdAt, boolean active) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.dob = dob;
        this.address = address;
        this.phone = phone;
        this.cccd = cccd;
        this.email = email;
        this.createdAt = createdAt;
        this.active = active;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public Date getDob() { return dob; }
    public void setDob(Date dob) { this.dob = dob; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getCccd() { return cccd; }
    public void setCccd(String cccd) { this.cccd = cccd; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    @Override
    public String toString() {
        return "Patient{id='" + id + "', name='" + name + "', phone='" + phone + "'}";
    }
}
