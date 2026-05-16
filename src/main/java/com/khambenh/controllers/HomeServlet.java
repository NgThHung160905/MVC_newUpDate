package com.khambenh.controllers;

import com.khambenh.dao.DashboardDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "HomeServlet", urlPatterns = {"/home"})
public class HomeServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Khởi tạo DashboardDAO để truy vấn các số liệu thống kê tổng quát từ CSDL
        DashboardDAO dao = new DashboardDAO();
        
        // Gắn các con số thống kê vào request để truyền sang giao diện hiển thị (home.jsp)
        request.setAttribute("totalPatients", dao.getTotalPatients());
        request.setAttribute("totalDoctors", dao.getTotalDoctors());
        request.setAttribute("totalPrescriptions", dao.getTotalPrescriptions());
        request.setAttribute("totalMedicines", dao.getTotalMedicines());
        
        // Chuyển hướng tới file giao diện chính (Dashboard)
        request.getRequestDispatcher("/views/home.jsp").forward(request, response);
    }
}
