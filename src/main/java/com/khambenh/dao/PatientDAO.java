package com.khambenh.dao;

import com.khambenh.models.Patient;
import com.khambenh.utils.DBContext;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class PatientDAO {

    public List<Patient> getAll() {
        List<Patient> list = new ArrayList<>();
        String sql = "SELECT * FROM Danhsachbenhnhan ORDER BY Ngaytao DESC";
        try (Connection conn = new DBContext().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(extractPatient(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public Patient getById(String id) {
        String sql = "SELECT * FROM Danhsachbenhnhan WHERE Mabenhnhan = ?";
        try (Connection conn = new DBContext().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return extractPatient(rs);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean insert(Patient p, String userCreate) {
        String sql = "INSERT INTO Danhsachbenhnhan(Mabenhnhan, Tenbenhnhan, Gioitinh, Ngaysinh, Diachi, Sodienthoai, CCCD, Email, UserCreate) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = new DBContext().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getId());
            ps.setString(2, p.getName());
            ps.setString(3, p.getGender());
            ps.setDate(4, p.getDob() != null ? new java.sql.Date(p.getDob().getTime()) : null);
            ps.setString(5, p.getAddress());
            ps.setString(6, p.getPhone());
            ps.setString(7, p.getCccd());
            ps.setString(8, p.getEmail());
            ps.setString(9, userCreate);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean update(Patient p, String userUpdate) {
        String sql = "UPDATE Danhsachbenhnhan SET Tenbenhnhan=?, Gioitinh=?, Ngaysinh=?, Diachi=?, Sodienthoai=?, CCCD=?, Email=?, UserUpdate=?, DateUpdate=GETDATE(), Hieuluc=? WHERE Mabenhnhan=?";
        try (Connection conn = new DBContext().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getName());
            ps.setString(2, p.getGender());
            ps.setDate(3, p.getDob() != null ? new java.sql.Date(p.getDob().getTime()) : null);
            ps.setString(4, p.getAddress());
            ps.setString(5, p.getPhone());
            ps.setString(6, p.getCccd());
            ps.setString(7, p.getEmail());
            ps.setString(8, userUpdate);
            ps.setBoolean(9, p.isActive());
            ps.setString(10, p.getId());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(String id) {
        // Soft delete
        String sql = "UPDATE Danhsachbenhnhan SET Hieuluc = 0 WHERE Mabenhnhan = ?";
        try (Connection conn = new DBContext().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    private Patient extractPatient(ResultSet rs) throws Exception {
        Patient p = new Patient();
        p.setId(rs.getString("Mabenhnhan"));
        p.setName(rs.getString("Tenbenhnhan"));
        p.setGender(rs.getString("Gioitinh"));
        p.setDob(rs.getDate("Ngaysinh"));
        p.setAddress(rs.getString("Diachi"));
        p.setPhone(rs.getString("Sodienthoai"));
        p.setCccd(rs.getString("CCCD"));
        p.setEmail(rs.getString("Email"));
        p.setCreatedAt(rs.getTimestamp("Ngaytao"));
        p.setActive(rs.getBoolean("Hieuluc"));
        return p;
    }
}
