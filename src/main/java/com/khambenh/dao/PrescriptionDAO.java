package com.khambenh.dao;

import com.khambenh.models.Prescription;
import com.khambenh.models.PrescriptionDetail;
import com.khambenh.utils.DBContext;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class PrescriptionDAO {
    public List<Prescription> getAll() {
        List<Prescription> list = new ArrayList<>();
        String sql = "SELECT t.*, p.Tenbenhnhan, d.TenBacSi FROM ToaThuoc t " +
                     "LEFT JOIN Danhsachbenhnhan p ON t.Mabenhnhan = p.Mabenhnhan " +
                     "LEFT JOIN DanhsachBacSi d ON t.MABACSI = d.MABACSI " +
                     "ORDER BY t.NgayKe DESC";
        try (Connection conn = new DBContext().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Prescription p = new Prescription();
                p.setId(rs.getString("MaToaThuoc"));
                p.setPatientId(rs.getString("Mabenhnhan"));
                p.setPatientName(rs.getString("Tenbenhnhan"));
                p.setDoctorId(rs.getString("MABACSI"));
                p.setDoctorName(rs.getString("TenBacSi"));
                p.setDate(rs.getTimestamp("NgayKe"));
                p.setNote(rs.getString("Ghichu"));
                list.add(p);
            }
        } catch(Exception e) { e.printStackTrace(); }
        return list;
    }

    public Prescription getById(String id) {
        Prescription p = null;
        String sql = "SELECT t.*, b.Tenbenhnhan, d.TenBacSi FROM ToaThuoc t " +
                     "LEFT JOIN Danhsachbenhnhan b ON t.Mabenhnhan = b.Mabenhnhan " +
                     "LEFT JOIN DanhsachBacSi d ON t.MABACSI = d.MABACSI " +
                     "WHERE t.MaToaThuoc = ?";
        try (Connection conn = new DBContext().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    p = new Prescription();
                    p.setId(rs.getString("MaToaThuoc"));
                    p.setPatientId(rs.getString("Mabenhnhan"));
                    p.setPatientName(rs.getString("Tenbenhnhan"));
                    p.setDoctorId(rs.getString("MABACSI"));
                    p.setDoctorName(rs.getString("TenBacSi"));
                    p.setDate(rs.getTimestamp("NgayKe"));
                    p.setNote(rs.getString("Ghichu"));
                    p.setDetails(getDetails(id));
                }
            }
        } catch(Exception e) { e.printStackTrace(); }
        return p;
    }

    private List<PrescriptionDetail> getDetails(String prescriptionId) {
        List<PrescriptionDetail> list = new ArrayList<>();
        String sql = "SELECT ct.*, t.TenThuoc FROM ToaThuoc_CT ct " +
                     "LEFT JOIN TenThuoc t ON ct.MaThuoc = t.MaThuoc " +
                     "WHERE ct.MaToaThuoc = ?";
        try (Connection conn = new DBContext().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, prescriptionId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    PrescriptionDetail d = new PrescriptionDetail();
                    d.setId(rs.getInt("ID"));
                    d.setPrescriptionId(rs.getString("MaToaThuoc"));
                    d.setMedicineId(rs.getString("MaThuoc"));
                    d.setMedicineName(rs.getString("TenThuoc"));
                    d.setQuantity(rs.getInt("Soluong"));
                    d.setUnit(rs.getString("Donvitinh"));
                    d.setUsage(rs.getString("CachDung"));
                    list.add(d);
                }
            }
        } catch(Exception e) { e.printStackTrace(); }
        return list;
    }

    public boolean insert(Prescription p) {
        Connection conn = null;
        try {
            conn = new DBContext().getConnection();
            conn.setAutoCommit(false); // Transaction

            String sqlToaThuoc = "INSERT INTO ToaThuoc(MaToaThuoc, Mabenhnhan, MABACSI, Ghichu, UserCreate) VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(sqlToaThuoc)) {
                ps.setString(1, p.getId());
                ps.setString(2, p.getPatientId());
                ps.setString(3, p.getDoctorId());
                ps.setString(4, p.getNote());
                ps.setString(5, "system"); // should get from session normally
                ps.executeUpdate();
            }

            if (p.getDetails() != null && !p.getDetails().isEmpty()) {
                String sqlChiTiet = "INSERT INTO ToaThuoc_CT(MaToaThuoc, MaThuoc, Soluong, Donvitinh, CachDung) VALUES (?, ?, ?, ?, ?)";
                try (PreparedStatement psCT = conn.prepareStatement(sqlChiTiet)) {
                    for (PrescriptionDetail d : p.getDetails()) {
                        psCT.setString(1, p.getId());
                        psCT.setString(2, d.getMedicineId());
                        psCT.setInt(3, d.getQuantity());
                        psCT.setString(4, d.getUnit());
                        psCT.setString(5, d.getUsage());
                        psCT.addBatch();
                    }
                    psCT.executeBatch();
                }
            }

            conn.commit();
            return true;
        } catch (Exception e) {
            try { if (conn != null) conn.rollback(); } catch (Exception ex) {}
            e.printStackTrace();
        } finally {
            try { if (conn != null) { conn.setAutoCommit(true); conn.close(); } } catch (Exception e) {}
        }
        return false;
    }

    public boolean update(Prescription p) {
        Connection conn = null;
        try {
            conn = new DBContext().getConnection();
            conn.setAutoCommit(false);

            String sqlToaThuoc = "UPDATE ToaThuoc SET Mabenhnhan = ?, MABACSI = ?, Ghichu = ? WHERE MaToaThuoc = ?";
            try (PreparedStatement ps = conn.prepareStatement(sqlToaThuoc)) {
                ps.setString(1, p.getPatientId());
                ps.setString(2, p.getDoctorId());
                ps.setString(3, p.getNote());
                ps.setString(4, p.getId());
                ps.executeUpdate();
            }

            String sqlDelCT = "DELETE FROM ToaThuoc_CT WHERE MaToaThuoc = ?";
            try (PreparedStatement psDel = conn.prepareStatement(sqlDelCT)) {
                psDel.setString(1, p.getId());
                psDel.executeUpdate();
            }

            if (p.getDetails() != null && !p.getDetails().isEmpty()) {
                String sqlChiTiet = "INSERT INTO ToaThuoc_CT(MaToaThuoc, MaThuoc, Soluong, Donvitinh, CachDung) VALUES (?, ?, ?, ?, ?)";
                try (PreparedStatement psCT = conn.prepareStatement(sqlChiTiet)) {
                    for (PrescriptionDetail d : p.getDetails()) {
                        psCT.setString(1, p.getId());
                        psCT.setString(2, d.getMedicineId());
                        psCT.setInt(3, d.getQuantity());
                        psCT.setString(4, d.getUnit());
                        psCT.setString(5, d.getUsage());
                        psCT.addBatch();
                    }
                    psCT.executeBatch();
                }
            }

            conn.commit();
            return true;
        } catch (Exception e) {
            try { if (conn != null) conn.rollback(); } catch (Exception ex) {}
            e.printStackTrace();
        } finally {
            try { if (conn != null) { conn.setAutoCommit(true); conn.close(); } } catch (Exception e) {}
        }
        return false;
    }

    public boolean delete(String id) {
        Connection conn = null;
        try {
            conn = new DBContext().getConnection();
            conn.setAutoCommit(false);
            
            String sqlCT = "DELETE FROM ToaThuoc_CT WHERE MaToaThuoc = ?";
            try (PreparedStatement psCT = conn.prepareStatement(sqlCT)) {
                psCT.setString(1, id);
                psCT.executeUpdate();
            }
            
            String sql = "DELETE FROM ToaThuoc WHERE MaToaThuoc = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, id);
                ps.executeUpdate();
            }
            
            conn.commit();
            return true;
        } catch(Exception e) {
            try { if (conn != null) conn.rollback(); } catch(Exception ex) {}
            e.printStackTrace();
        } finally {
            try { if (conn != null) { conn.setAutoCommit(true); conn.close(); } } catch(Exception e) {}
        }
        return false;
    }
}
