package com.khambenh.dao;

import com.khambenh.models.User;
import com.khambenh.utils.DBContext;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {
    
    // Hàm xử lý Đăng nhập
    // Truy vấn cơ sở dữ liệu để tìm kiếm tài khoản, đồng thời JOIN với bảng Role để lấy quyền hạn
    public User login(String username, String password) {
        String sql = "SELECT u.*, r.RoleName FROM KhamBenh_User u " +
                     "LEFT JOIN KhamBenh_User_Role ur ON u.UserID = ur.UserID " +
                     "LEFT JOIN KhamBenh_Role r ON ur.RoleID = r.RoleID " +
                     "WHERE u.Username = ? AND u.Password = ? AND u.Status = 1"; // Status = 1 nghĩa là tài khoản đang hoạt động
        try (Connection conn = new DBContext().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, username);
            ps.setString(2, password);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    User user = new User();
                    user.setUserID(rs.getInt("UserID"));
                    user.setUsername(rs.getString("Username"));
                    user.setPassword(rs.getString("Password"));
                    user.setFullname(rs.getString("Fullname"));
                    user.setEmail(rs.getString("Email"));
                    user.setStatus(rs.getBoolean("Status"));
                    user.setRoleName(rs.getString("RoleName"));
                    return user;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // Hàm xử lý Đăng ký tài khoản mới
    // Thực hiện thêm dữ liệu vào 2 bảng (User và User_Role) trong cùng 1 Transaction
    public boolean register(User user, String roleName) {
        String sqlUser = "INSERT INTO KhamBenh_User (Username, Password, Fullname, Email, Status) VALUES (?, ?, ?, ?, 1)";
        String sqlRole = "INSERT INTO KhamBenh_User_Role (UserID, RoleID) VALUES (?, (SELECT RoleID FROM KhamBenh_Role WHERE RoleName = ?))";
        Connection conn = null;
        try {
            conn = new DBContext().getConnection();
            // Tắt auto commit để thực hiện Transaction (Nếu một lệnh bị lỗi, tất cả sẽ bị hủy bỏ để tránh rác dữ liệu)
            conn.setAutoCommit(false);
            
            int newUserId = 0;
            // Statement 1: Thêm tài khoản vào bảng KhamBenh_User và lấy ID tự tăng (RETURN_GENERATED_KEYS)
            try (PreparedStatement psUser = conn.prepareStatement(sqlUser, PreparedStatement.RETURN_GENERATED_KEYS)) {
                psUser.setString(1, user.getUsername());
                psUser.setString(2, user.getPassword());
                psUser.setString(3, user.getFullname());
                psUser.setString(4, user.getEmail());
                psUser.executeUpdate();
                
                // Lấy ID tự động sinh ra
                try (ResultSet rs = psUser.getGeneratedKeys()) {
                    if (rs.next()) {
                        newUserId = rs.getInt(1);
                    }
                }
            }
            
            // Nếu insert thành công User
            if (newUserId > 0) {
                // Statement 2: Gán quyền (Role) cho User vừa tạo
                try (PreparedStatement psRole = conn.prepareStatement(sqlRole)) {
                    psRole.setInt(1, newUserId);
                    psRole.setString(2, roleName);
                    psRole.executeUpdate();
                }
                
                // Tự động tạo hồ sơ Bác sĩ nếu đăng ký role DOCTOR
                if ("DOCTOR".equals(roleName)) {
                    String sqlDoctor = "INSERT INTO DanhsachBacSi (MABACSI, TenBacSi, Email, ChuyenKhoa, UserCreate) VALUES (?, ?, ?, ?, ?)";
                    try (PreparedStatement psDoc = conn.prepareStatement(sqlDoctor)) {
                        psDoc.setString(1, "BS_" + newUserId);
                        psDoc.setString(2, user.getFullname());
                        psDoc.setString(3, user.getEmail());
                        psDoc.setString(4, "Chưa phân khoa");
                        psDoc.setString(5, user.getUsername());
                        psDoc.executeUpdate();
                    }
                }
            }
            
            // Nếu mọi thứ trơn tru, Commit để ghi vĩnh viễn vào DB
            conn.commit();
            return true;
        } catch (Exception e) {
            // Nếu có bất kỳ lỗi nào xảy ra (ví dụ trùng Username), Rollback (hủy bỏ toàn bộ thao tác từ đầu)
            try { if (conn != null) conn.rollback(); } catch (Exception ex) {}
            e.printStackTrace();
        } finally {
            // Khôi phục lại trạng thái commit ban đầu và đóng kết nối
            try { if (conn != null) { conn.setAutoCommit(true); conn.close(); } } catch (Exception e) {}
        }
        return false;
    }
    
    // Hàm kiểm tra xem tên đăng nhập đã có người nào dùng chưa
    public boolean isUsernameExists(String username) {
        // Chỉ cần SELECT 1 thay vì toàn bộ các cột để tiết kiệm tài nguyên
        String sql = "SELECT 1 FROM KhamBenh_User WHERE Username = ?";
        try (Connection conn = new DBContext().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch(Exception e) { e.printStackTrace(); }
        return false;
    }
}
