package com.khambenh.controllers;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet(name = "LogoutServlet", urlPatterns = {"/logout"})
public class LogoutServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Lấy phiên làm việc hiện tại (nếu có, false = không tạo mới nếu chưa có)
        HttpSession session = request.getSession(false);
        if (session != null) {
            // Hủy toàn bộ phiên làm việc. 
            // Lệnh này cũng sẽ tự động gọi hàm valueUnbound trong User.java để xóa tài khoản khỏi danh sách activeUsers
            session.invalidate();
        }
        // Chuyển hướng người dùng về trang đăng nhập
        response.sendRedirect(request.getContextPath() + "/login");
    }
}
