package com.khambenh.dao;

import com.khambenh.models.Medicine;
import com.khambenh.utils.DBContext;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MedicineDAO {
    
    // Hàm lấy danh sách toàn bộ Thuốc
    public List<Medicine> getAll() {
        List<Medicine> list = new ArrayList<>();
        // Truy vấn tất cả danh mục thuốc, sắp xếp theo tên (A-Z)
        String sql = "SELECT * FROM TenThuoc ORDER BY TenThuoc ASC";
        try (Connection conn = new DBContext().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Medicine m = new Medicine();
                m.setId(rs.getString("MaThuoc"));
                m.setName(rs.getString("TenThuoc"));
                m.setUnit(rs.getString("Donvitinh"));
                m.setPrice(rs.getDouble("GiaThuoc"));
                m.setActive(rs.getBoolean("Hieuluc"));
                try { m.setNote(rs.getString("GhiChu")); } catch (Exception ignored) {}
                list.add(m);
            }
        } catch(Exception e) { e.printStackTrace(); }
        return list;
    }

    // Hàm lấy danh sách các thuốc ĐANG ĐƯỢC BÁN (Hieuluc = 1)
    // Thường dùng khi kê đơn, không hiển thị các loại thuốc đã ngừng kinh doanh
    public List<Medicine> getAllActive() {
        List<Medicine> list = new ArrayList<>();
        String sql = "SELECT * FROM TenThuoc WHERE Hieuluc = 1 ORDER BY TenThuoc ASC";
        try (Connection conn = new DBContext().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Medicine m = new Medicine();
                m.setId(rs.getString("MaThuoc"));
                m.setName(rs.getString("TenThuoc"));
                m.setUnit(rs.getString("Donvitinh"));
                m.setPrice(rs.getDouble("GiaThuoc"));
                m.setActive(rs.getBoolean("Hieuluc"));
                try { m.setNote(rs.getString("GhiChu")); } catch (Exception ignored) {}
                list.add(m);
            }
        } catch(Exception e) { e.printStackTrace(); }
        return list;
    }

    // Hàm lấy thông tin chi tiết một loại thuốc theo Mã Thuốc
    public Medicine getById(String id) {
        String sql = "SELECT * FROM TenThuoc WHERE MaThuoc = ?";
        try (Connection conn = new DBContext().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Medicine m = new Medicine();
                    m.setId(rs.getString("MaThuoc"));
                    m.setName(rs.getString("TenThuoc"));
                    m.setUnit(rs.getString("Donvitinh"));
                    m.setPrice(rs.getDouble("GiaThuoc"));
                    m.setActive(rs.getBoolean("Hieuluc"));
                    try { m.setNote(rs.getString("GhiChu")); } catch (Exception ignored) {}
                    return m;
                }
            }
        } catch(Exception e) { e.printStackTrace(); }
        return null;
    }

    // Hàm thêm mới một loại thuốc vào Kho
    public boolean insert(Medicine m, String username) {
        String sql = "INSERT INTO TenThuoc(MaThuoc, TenThuoc, Donvitinh, GiaThuoc, Hieuluc, GhiChu) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = new DBContext().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, m.getId());
            ps.setString(2, m.getName());
            ps.setString(3, m.getUnit());
            ps.setDouble(4, m.getPrice());
            ps.setBoolean(5, m.isActive());
            ps.setString(6, m.getNote());
            return ps.executeUpdate() > 0;
        } catch(Exception e) { e.printStackTrace(); }
        return false;
    }

    // Hàm cập nhật thông tin thuốc (Giá, đơn vị, trạng thái)
    public boolean update(Medicine m, String username) {
        String sql = "UPDATE TenThuoc SET TenThuoc = ?, Donvitinh = ?, GiaThuoc = ?, Hieuluc = ?, GhiChu = ? WHERE MaThuoc = ?";
        try (Connection conn = new DBContext().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, m.getName());
            ps.setString(2, m.getUnit());
            ps.setDouble(3, m.getPrice());
            ps.setBoolean(4, m.isActive());
            ps.setString(5, m.getNote());
            ps.setString(6, m.getId());
            return ps.executeUpdate() > 0;
        } catch(Exception e) { e.printStackTrace(); }
        return false;
    }

    // Hàm Xóa Thuốc khỏi danh mục (Xóa mềm - Soft Delete)
    public boolean delete(String id) {
        // Cập nhật trạng thái Hieuluc = 0 để ngừng kinh doanh thay vì dùng lệnh DELETE FROM làm mất lịch sử mua bán
        String sql = "UPDATE TenThuoc SET Hieuluc = 0 WHERE MaThuoc = ?";
        try (Connection conn = new DBContext().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            return ps.executeUpdate() > 0;
        } catch(Exception e) { e.printStackTrace(); }
        return false;
    }
}
