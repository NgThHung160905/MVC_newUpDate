package com.khambenh.models;

import javax.servlet.http.HttpSessionBindingEvent;
import javax.servlet.http.HttpSessionBindingListener;

public class User implements HttpSessionBindingListener {
    private int userID;
    private String username;
    private String password;
    private String fullname;
    private String email;
    private boolean status;
    private String roleName; // Trích xuất từ bảng Role

    public User() {
    }

    public User(int userID, String username, String password, String fullname, String email, boolean status) {
        this.userID = userID;
        this.username = username;
        this.password = password;
        this.fullname = fullname;
        this.email = email;
        this.status = status;
    }

    public int getUserID() { return userID; }
    public void setUserID(int userID) { this.userID = userID; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getFullname() { return fullname; }
    public void setFullname(String fullname) { this.fullname = fullname; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public boolean isStatus() { return status; }
    public void setStatus(boolean status) { this.status = status; }
    public String getRoleName() { return roleName; }
    public void setRoleName(String roleName) { this.roleName = roleName; }

    @Override
    public String toString() {
        return "User{" + "userID=" + userID + ", username=" + username + ", fullname=" + fullname + ", roleName=" + roleName + '}';
    }

    @Override
    public void valueBound(HttpSessionBindingEvent event) {
        // Tự động được gọi khi session.setAttribute("LOGIN_USER", user)
    }

    @Override
    public void valueUnbound(HttpSessionBindingEvent event) {
        // Tự động được gọi khi session.removeAttribute, session.invalidate() hoặc hết hạn 30 phút
        try {
            java.util.Map<String, String> activeUsers = (java.util.Map<String, String>) event.getSession().getServletContext().getAttribute("activeUsers");
            if (activeUsers != null && this.username != null) {
                activeUsers.remove(this.username);
            }
        } catch (Exception e) {}
    }
}
