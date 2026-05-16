package com.khambenh.controllers;

import com.khambenh.dao.UserDAO;
import com.khambenh.models.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "RegisterServlet", urlPatterns = {"/register"})
public class RegisterServlet extends HttpServlet {
    
    private UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Chuyển hướng người dùng tới giao diện trang đăng ký (register.jsp) khi truy cập bằng GET
        request.getRequestDispatcher("/views/register.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Thiết lập bảng mã UTF-8 để hỗ trợ nhận tiếng Việt có dấu từ form
        request.setCharacterEncoding("UTF-8");
        
        // Lấy các thông tin do người dùng điền vào form đăng ký
        String username = request.getParameter("username");
        String fullname = request.getParameter("fullname");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");
        String roleName = request.getParameter("roleName");
        
        // Kiểm tra logic 1: Mật khẩu và Mật khẩu xác nhận phải giống nhau
        if (!password.equals(confirmPassword)) {
            request.setAttribute("error", "Mật khẩu xác nhận không khớp!");
            request.getRequestDispatcher("/views/register.jsp").forward(request, response);
            return; // Dừng xử lý nếu có lỗi
        }
        
        // Kiểm tra logic 2: Kiểm tra xem Tên đăng nhập đã có người nào dùng chưa trong CSDL
        if (userDAO.isUsernameExists(username)) {
            request.setAttribute("error", "Tên đăng nhập đã tồn tại!");
            request.getRequestDispatcher("/views/register.jsp").forward(request, response);
            return;
        }
        
        // Đóng gói dữ liệu vào một đối tượng User
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setFullname(fullname);
        user.setEmail(email);
        
        // Nếu người dùng không chọn chức vụ (hoặc truyền lên bị rỗng), mặc định sẽ cho họ làm Bác Sĩ
        if (roleName == null || roleName.isEmpty()) {
            roleName = "DOCTOR"; // Default role if not selected
        }
        
        // Gọi hàm register trong DAO để lưu tài khoản vào CSDL. 
        // Hàm này sử dụng Transaction để đảm bảo lưu thành công cả User và Role
        if (userDAO.register(user, roleName)) {
            // Đăng ký thành công -> Chuyển hướng về trang đăng nhập kèm theo tham số báo hiệu thành công
            response.sendRedirect(request.getContextPath() + "/login?registerSuccess=true");
        } else {
            // Đăng ký thất bại (lỗi kết nối DB hoặc lỗi SQL)
            request.setAttribute("error", "Đăng ký thất bại, vui lòng thử lại sau.");
            request.getRequestDispatcher("/views/register.jsp").forward(request, response);
        }
    }
}
