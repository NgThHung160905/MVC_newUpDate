package com.khambenh.dao;

import com.khambenh.utils.DBContext;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DashboardDAO {
    public int getTotalPatients() {
        return getCount("SELECT COUNT(*) FROM Danhsachbenhnhan WHERE Hieuluc = 1");
    }

    public int getTotalDoctors() {
        return getCount("SELECT COUNT(*) FROM DanhsachBacSi WHERE Hieuluc = 1");
    }

    public int getTotalPrescriptions() {
        return getCount("SELECT COUNT(*) FROM ToaThuoc");
    }

    public int getTotalMedicines() {
        return getCount("SELECT COUNT(*) FROM TenThuoc WHERE Hieuluc = 1");
    }

    private int getCount(String sql) {
        try (Connection conn = new DBContext().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
}
