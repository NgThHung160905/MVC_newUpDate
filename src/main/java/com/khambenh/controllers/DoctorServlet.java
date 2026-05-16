package com.khambenh.controllers;

import com.khambenh.dao.DoctorDAO;
import com.khambenh.models.Doctor;
import com.khambenh.models.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "DoctorServlet", urlPatterns = {"/doctors"})
public class DoctorServlet extends HttpServlet {
    private DoctorDAO doctorDAO = new DoctorDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Tham số action dùng để xác định người dùng muốn làm gì (xem danh sách, thêm, sửa, hay xóa)
        String action = request.getParameter("action");
        if (action == null) {
            action = "list"; // Mặc định nếu không truyền action thì sẽ hiển thị danh sách
        }

        // Điều hướng xử lý dựa theo action
        switch (action) {
            case "add":
                // Mở giao diện Form điền thông tin Bác sĩ mới
                request.getRequestDispatcher("/views/doctor-form.jsp").forward(request, response);
                break;
            case "edit":
                // Lấy thông tin Bác sĩ dựa vào ID được truyền trên URL để đổ dữ liệu vào Form sửa
                String id = request.getParameter("id");
                Doctor doctor = doctorDAO.getById(id);
                request.setAttribute("doctor", doctor);
                request.getRequestDispatcher("/views/doctor-form.jsp").forward(request, response);
                break;
            case "delete":
                // Xóa (thực chất là ẩn/soft-delete) Bác sĩ dựa vào ID, sau đó tải lại danh sách
                String deleteId = request.getParameter("id");
                doctorDAO.delete(deleteId);
                response.sendRedirect(request.getContextPath() + "/doctors");
                break;
            default:
                // Mặc định: Lấy toàn bộ danh sách bác sĩ từ CSDL và hiển thị ra giao diện
                request.setAttribute("doctors", doctorDAO.getAll());
                request.getRequestDispatcher("/views/doctor-list.jsp").forward(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Hỗ trợ tiếng Việt khi submit Form
        request.setCharacterEncoding("UTF-8");
        
        // Nhận toàn bộ tham số người dùng nhập từ Form
        String id = request.getParameter("id");
        String name = request.getParameter("name");
        String specialty = request.getParameter("specialty");
        String phone = request.getParameter("phone");
        String email = request.getParameter("email");
        String address = request.getParameter("address");
        // Checkbox trả về null nếu không tích, ngược lại sẽ trả về chuỗi "on"
        boolean active = request.getParameter("active") != null;

        // Đóng gói dữ liệu vào Model
        Doctor doctor = new Doctor();
        doctor.setId(id);
        doctor.setName(name);
        doctor.setSpecialty(specialty);
        doctor.setPhone(phone);
        doctor.setEmail(email);
        doctor.setAddress(address);
        doctor.setActive(active);

        // Lấy thông tin người đang thao tác (admin, staff...) để ghi dấu vết kiểm toán (audit trail)
        User currentUser = (User) request.getSession().getAttribute("LOGIN_USER");
        String username = currentUser != null ? currentUser.getUsername() : "system";

        // Biến isEdit xác định xem Form này là Form Thêm mới hay Form Sửa
        String isEdit = request.getParameter("isEdit");
        if ("true".equals(isEdit)) {
            // Nếu là cập nhật thông tin
            doctorDAO.update(doctor, username);
        } else {
            // Nếu là thêm mới bác sĩ
            doctorDAO.insert(doctor, username);
        }

        // Trở về trang danh sách bác sĩ sau khi lưu thành công
        response.sendRedirect(request.getContextPath() + "/doctors");
    }
}
