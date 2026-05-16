package com.khambenh.controllers;

import com.khambenh.dao.UserDAO;
import com.khambenh.models.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet(name = "LoginServlet", urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Chuyển hướng người dùng tới giao diện trang đăng nhập (login.jsp) khi truy cập đường dẫn /login
        request.getRequestDispatcher("/views/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Lấy thông tin tài khoản và mật khẩu người dùng nhập từ form HTML
        String user = request.getParameter("username");
        String pass = request.getParameter("password");
        
        // Gọi tới tầng DAO (Data Access Object) để kiểm tra thông tin đăng nhập với CSDL SQL Server
        UserDAO dao = new UserDAO();
        User loggedInUser = dao.login(user, pass);
        
        // Nếu đăng nhập thành công (tài khoản & mật khẩu đúng)
        if (loggedInUser != null) {
            // Lấy danh sách các tài khoản đang hoạt động (Online) từ bộ nhớ chung của toàn bộ ứng dụng (ServletContext)
            java.util.Map<String, String> activeUsers = (java.util.Map<String, String>) getServletContext().getAttribute("activeUsers");
            if (activeUsers == null) {
                activeUsers = new java.util.concurrent.ConcurrentHashMap<>(); // Sử dụng ConcurrentHashMap để an toàn khi có nhiều truy cập cùng lúc
                getServletContext().setAttribute("activeUsers", activeUsers);
            }
            
            // Kiểm tra xem tài khoản này có đang đăng nhập ở một thiết bị khác hay không
            // (và chưa bấm Đăng xuất hoặc chưa hết hạn phiên 30 phút)
            if (activeUsers.containsKey(loggedInUser.getUsername())) {
                // Nếu có, từ chối đăng nhập và trả về thông báo lỗi
                request.setAttribute("ERROR", "Tài khoản đang được đăng nhập trên một thiết bị khác! Vui lòng đăng xuất ở thiết bị cũ trước.");
                request.getRequestDispatcher("/views/login.jsp").forward(request, response);
                return;
            }

            // Nếu an toàn, tạo một phiên làm việc (Session) mới cho người dùng
            HttpSession session = request.getSession();
            // Lưu thông tin người dùng vào Session. Lệnh này sẽ tự động kích hoạt hàm valueBound trong model User.java
            session.setAttribute("LOGIN_USER", loggedInUser);
            
            // Thêm người dùng vào danh sách đang online (Key: Tên tài khoản, Value: ID của phiên làm việc)
            activeUsers.put(loggedInUser.getUsername(), session.getId());
            
            // Chuyển hướng người dùng tới trang chủ Dashboard
            response.sendRedirect(request.getContextPath() + "/home");
        } else {
            // Nếu đăng nhập thất bại, trả về lỗi và yêu cầu nhập lại
            request.setAttribute("ERROR", "Tài khoản hoặc mật khẩu không đúng!");
            request.getRequestDispatcher("/views/login.jsp").forward(request, response);
        }
    }
}
