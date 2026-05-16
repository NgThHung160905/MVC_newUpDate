package com.khambenh.models;

import java.util.Date;

public class Diagnosis {
    private int id; // ID
    private String patientId; // Mabenhnhan
    private String patientName; // Tên hiển thị join từ DB
    private String diagnosis; // Chuandoan
    private String doctorId; // MABACSI
    private String doctorName; // Tên hiển thị
    private Date date; // Ngay
    
    public Diagnosis() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getPatientId() { return patientId; }
    public void setPatientId(String patientId) { this.patientId = patientId; }
    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }
    public String getDiagnosis() { return diagnosis; }
    public void setDiagnosis(String diagnosis) { this.diagnosis = diagnosis; }
    public String getDoctorId() { return doctorId; }
    public void setDoctorId(String doctorId) { this.doctorId = doctorId; }
    public String getDoctorName() { return doctorName; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }
    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }
}
