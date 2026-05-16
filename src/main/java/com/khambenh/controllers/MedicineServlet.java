package com.khambenh.controllers;

import com.khambenh.dao.MedicineDAO;
import com.khambenh.models.Medicine;
import com.khambenh.models.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "MedicineServlet", urlPatterns = {"/medicines"})
public class MedicineServlet extends HttpServlet {
    private MedicineDAO medicineDAO = new MedicineDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Tham số action dùng để phân loại hành động (list = xem, add = thêm, edit = sửa, delete = xóa)
        String action = request.getParameter("action");
        if (action == null) {
            action = "list"; // Mặc định hiển thị danh sách nếu không có action
        }

        // Điều hướng tương ứng với action
        switch (action) {
            case "add":
                // Mở Form thêm mới Thuốc
                request.getRequestDispatcher("/views/medicine-form.jsp").forward(request, response);
                break;
            case "edit":
                // Lấy thông tin Thuốc cần sửa bằng ID và chuyển sang Form để người dùng chỉnh sửa
                String id = request.getParameter("id");
                Medicine m = medicineDAO.getById(id);
                request.setAttribute("medicine", m);
                request.getRequestDispatcher("/views/medicine-form.jsp").forward(request, response);
                break;
            case "delete":
                // Gọi hàm xóa Thuốc trong DAO (chỉ cập nhật cờ Hieuluc = 0 chứ không xóa vật lý)
                String deleteId = request.getParameter("id");
                medicineDAO.delete(deleteId);
                response.sendRedirect(request.getContextPath() + "/medicines");
                break;
            default:
                // Lấy toàn bộ danh sách thuốc và hiển thị lên bảng
                request.setAttribute("medicines", medicineDAO.getAll());
                request.getRequestDispatcher("/views/medicine-list.jsp").forward(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Hỗ trợ tiếng Việt khi gửi dữ liệu từ Form
        request.setCharacterEncoding("UTF-8");

        // Lấy dữ liệu thuốc được nhập từ Form
        String id = request.getParameter("id");
        String name = request.getParameter("name");
        String unit = request.getParameter("unit");
        String priceStr = request.getParameter("price");
        boolean active = request.getParameter("active") != null;

        // Ép kiểu giá tiền từ chuỗi (String) sang số thực (Double)
        double price = 0;
        try {
            price = Double.parseDouble(priceStr);
        } catch(Exception e) {}

        // Đóng gói thông tin thuốc
        Medicine m = new Medicine();
        m.setId(id);
        m.setName(name);
        m.setUnit(unit);
        m.setPrice(price);
        m.setActive(active);
        m.setNote(request.getParameter("note")); // Lấy Ghi chú

        // Lưu lại người thực hiện (admin) để ghi vào cột UserCreate hoặc UserUpdate
        User currentUser = (User) request.getSession().getAttribute("LOGIN_USER");
        String username = currentUser != null ? currentUser.getUsername() : "system";

        // Phân biệt sửa (Update) hay thêm mới (Insert) thông qua biến ẩn isEdit
        String isEdit = request.getParameter("isEdit");
        if ("true".equals(isEdit)) {
            medicineDAO.update(m, username);
        } else {
            medicineDAO.insert(m, username);
        }

        // Hoàn tất, chuyển về trang danh sách Thuốc
        response.sendRedirect(request.getContextPath() + "/medicines");
    }
}
