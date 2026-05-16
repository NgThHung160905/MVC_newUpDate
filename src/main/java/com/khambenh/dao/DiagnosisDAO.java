package com.khambenh.dao;

import com.khambenh.models.Diagnosis;
import com.khambenh.utils.DBContext;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class DiagnosisDAO {
    public List<Diagnosis> getAll() {
        List<Diagnosis> list = new ArrayList<>();
        String sql = "SELECT c.*, p.Tenbenhnhan, d.TenBacSi FROM Chuandoanbenh c " +
                     "LEFT JOIN Danhsachbenhnhan p ON c.Mabenhnhan = p.Mabenhnhan " +
                     "LEFT JOIN DanhsachBacSi d ON c.MABACSI = d.MABACSI " +
                     "ORDER BY c.Ngay DESC";
        try (Connection conn = new DBContext().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Diagnosis d = new Diagnosis();
                d.setId(rs.getInt("ID"));
                d.setPatientId(rs.getString("Mabenhnhan"));
                d.setPatientName(rs.getString("Tenbenhnhan"));
                d.setDiagnosis(rs.getString("Chuandoan"));
                d.setDoctorId(rs.getString("MABACSI"));
                d.setDoctorName(rs.getString("TenBacSi"));
                d.setDate(rs.getTimestamp("Ngay"));
                list.add(d);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean insert(Diagnosis d) {
        String sql = "INSERT INTO Chuandoanbenh(Mabenhnhan, Chuandoan, MABACSI) VALUES (?, ?, ?)";
        try (Connection conn = new DBContext().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, d.getPatientId());
            ps.setString(2, d.getDiagnosis());
            ps.setString(3, d.getDoctorId());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public Diagnosis getById(int id) {
        String sql = "SELECT * FROM Chuandoanbenh WHERE ID = ?";
        try (Connection conn = new DBContext().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Diagnosis d = new Diagnosis();
                    d.setId(rs.getInt("ID"));
                    d.setPatientId(rs.getString("Mabenhnhan"));
                    d.setDiagnosis(rs.getString("Chuandoan"));
                    d.setDoctorId(rs.getString("MABACSI"));
                    d.setDate(rs.getTimestamp("Ngay"));
                    return d;
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }

    public boolean update(Diagnosis d) {
        String sql = "UPDATE Chuandoanbenh SET Mabenhnhan = ?, Chuandoan = ?, MABACSI = ? WHERE ID = ?";
        try (Connection conn = new DBContext().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, d.getPatientId());
            ps.setString(2, d.getDiagnosis());
            ps.setString(3, d.getDoctorId());
            ps.setInt(4, d.getId());
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM Chuandoanbenh WHERE ID = ?";
        try (Connection conn = new DBContext().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }
}
