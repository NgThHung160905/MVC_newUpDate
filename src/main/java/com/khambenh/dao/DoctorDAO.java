package com.khambenh.dao;

import com.khambenh.models.Doctor;
import com.khambenh.utils.DBContext;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class DoctorDAO {

    public List<Doctor> getAll() {
        List<Doctor> list = new ArrayList<>();
        String sql = "SELECT * FROM DanhsachBacSi ORDER BY DateCreate DESC";
        try (Connection conn = new DBContext().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(extractDoctor(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public Doctor getById(String id) {
        String sql = "SELECT * FROM DanhsachBacSi WHERE MABACSI = ?";
        try (Connection conn = new DBContext().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return extractDoctor(rs);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean insert(Doctor d, String userCreate) {
        String sql = "INSERT INTO DanhsachBacSi(MABACSI, TenBacSi, ChuyenKhoa, Sodienthoai, Email, Diachi, UserCreate) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = new DBContext().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, d.getId());
            ps.setString(2, d.getName());
            ps.setString(3, d.getSpecialty());
            ps.setString(4, d.getPhone());
            ps.setString(5, d.getEmail());
            ps.setString(6, d.getAddress());
            ps.setString(7, userCreate);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean update(Doctor d, String userUpdate) {
        String sql = "UPDATE DanhsachBacSi SET TenBacSi=?, ChuyenKhoa=?, Sodienthoai=?, Email=?, Diachi=?, UserUpdate=?, DateUpdate=GETDATE(), Hieuluc=? WHERE MABACSI=?";
        try (Connection conn = new DBContext().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, d.getName());
            ps.setString(2, d.getSpecialty());
            ps.setString(3, d.getPhone());
            ps.setString(4, d.getEmail());
            ps.setString(5, d.getAddress());
            ps.setString(6, userUpdate);
            ps.setBoolean(7, d.isActive());
            ps.setString(8, d.getId());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(String id) {
        // Soft delete
        String sql = "UPDATE DanhsachBacSi SET Hieuluc = 0 WHERE MABACSI = ?";
        try (Connection conn = new DBContext().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    private Doctor extractDoctor(ResultSet rs) throws Exception {
        Doctor d = new Doctor();
        d.setId(rs.getString("MABACSI"));
        d.setName(rs.getString("TenBacSi"));
        d.setSpecialty(rs.getString("ChuyenKhoa"));
        d.setPhone(rs.getString("Sodienthoai"));
        d.setEmail(rs.getString("Email"));
        d.setAddress(rs.getString("Diachi"));
        d.setActive(rs.getBoolean("Hieuluc"));
        return d;
    }
}
