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
        String action = request.getParameter("action");
        if (action == null) {
            action = "list";
        }

        switch (action) {
            case "add":
                request.getRequestDispatcher("/views/doctor-form.jsp").forward(request, response);
                break;
            case "edit":
                String id = request.getParameter("id");
                Doctor doctor = doctorDAO.getById(id);
                request.setAttribute("doctor", doctor);
                request.getRequestDispatcher("/views/doctor-form.jsp").forward(request, response);
                break;
            case "delete":
                String deleteId = request.getParameter("id");
                doctorDAO.delete(deleteId);
                response.sendRedirect(request.getContextPath() + "/doctors");
                break;
            default:
                request.setAttribute("doctors", doctorDAO.getAll());
                request.getRequestDispatcher("/views/doctor-list.jsp").forward(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        
        String id = request.getParameter("id");
        String name = request.getParameter("name");
        String specialty = request.getParameter("specialty");
        String phone = request.getParameter("phone");
        String email = request.getParameter("email");
        String address = request.getParameter("address");
        boolean active = request.getParameter("active") != null;

        Doctor doctor = new Doctor();
        doctor.setId(id);
        doctor.setName(name);
        doctor.setSpecialty(specialty);
        doctor.setPhone(phone);
        doctor.setEmail(email);
        doctor.setAddress(address);
        doctor.setActive(active);

        User currentUser = (User) request.getSession().getAttribute("LOGIN_USER");
        String username = currentUser != null ? currentUser.getUsername() : "system";

        String isEdit = request.getParameter("isEdit");
        if ("true".equals(isEdit)) {
            doctorDAO.update(doctor, username);
        } else {
            doctorDAO.insert(doctor, username);
        }

        response.sendRedirect(request.getContextPath() + "/doctors");
    }
}
