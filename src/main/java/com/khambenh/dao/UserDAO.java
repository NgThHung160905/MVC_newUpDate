package com.khambenh.dao;

import com.khambenh.models.User;
import com.khambenh.utils.DBContext;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {
    
    public User login(String username, String password) {
        String sql = "SELECT u.*, r.RoleName FROM KhamBenh_User u " +
                     "LEFT JOIN KhamBenh_User_Role ur ON u.UserID = ur.UserID " +
                     "LEFT JOIN KhamBenh_Role r ON ur.RoleID = r.RoleID " +
                     "WHERE u.Username = ? AND u.Password = ? AND u.Status = 1";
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

    public boolean register(User user, String roleName) {
        String sqlUser = "INSERT INTO KhamBenh_User (Username, Password, Fullname, Email, Status) VALUES (?, ?, ?, ?, 1)";
        String sqlRole = "INSERT INTO KhamBenh_User_Role (UserID, RoleID) VALUES (?, (SELECT RoleID FROM KhamBenh_Role WHERE RoleName = ?))";
        Connection conn = null;
        try {
            conn = new DBContext().getConnection();
            conn.setAutoCommit(false);
            
            int newUserId = 0;
            try (PreparedStatement psUser = conn.prepareStatement(sqlUser, PreparedStatement.RETURN_GENERATED_KEYS)) {
                psUser.setString(1, user.getUsername());
                psUser.setString(2, user.getPassword());
                psUser.setString(3, user.getFullname());
                psUser.setString(4, user.getEmail());
                psUser.executeUpdate();
                
                try (ResultSet rs = psUser.getGeneratedKeys()) {
                    if (rs.next()) {
                        newUserId = rs.getInt(1);
                    }
                }
            }
            
            if (newUserId > 0) {
                try (PreparedStatement psRole = conn.prepareStatement(sqlRole)) {
                    psRole.setInt(1, newUserId);
                    psRole.setString(2, roleName);
                    psRole.executeUpdate();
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
    
    public boolean isUsernameExists(String username) {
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
