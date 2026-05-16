package com.khambenh.controllers;

import com.khambenh.dao.PatientDAO;
import com.khambenh.models.Patient;
import com.khambenh.models.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

@WebServlet(name = "PatientServlet", urlPatterns = {"/patients"})
public class PatientServlet extends HttpServlet {
    private PatientDAO patientDAO = new PatientDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) {
            action = "list";
        }

        switch (action) {
            case "add":
                request.getRequestDispatcher("/views/patient-form.jsp").forward(request, response);
                break;
            case "edit":
                String id = request.getParameter("id");
                Patient patient = patientDAO.getById(id);
                request.setAttribute("patient", patient);
                request.getRequestDispatcher("/views/patient-form.jsp").forward(request, response);
                break;
            case "delete":
                String deleteId = request.getParameter("id");
                patientDAO.delete(deleteId);
                response.sendRedirect(request.getContextPath() + "/patients");
                break;
            default:
                request.setAttribute("patients", patientDAO.getAll());
                request.getRequestDispatcher("/views/patient-list.jsp").forward(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        
        String id = request.getParameter("id");
        String name = request.getParameter("name");
        String gender = request.getParameter("gender");
        String dobStr = request.getParameter("dob");
        String address = request.getParameter("address");
        String phone = request.getParameter("phone");
        String cccd = request.getParameter("cccd");
        String email = request.getParameter("email");
        boolean active = request.getParameter("active") != null;

        Date dob = null;
        try {
            if (dobStr != null && !dobStr.isEmpty()) {
                dob = new SimpleDateFormat("yyyy-MM-dd").parse(dobStr);
            }
        } catch (Exception e) {}

        Patient patient = new Patient();
        patient.setId(id);
        patient.setName(name);
        patient.setGender(gender);
        patient.setDob(dob);
        patient.setAddress(address);
        patient.setPhone(phone);
        patient.setCccd(cccd);
        patient.setEmail(email);
        patient.setActive(active);

        User currentUser = (User) request.getSession().getAttribute("LOGIN_USER");
        String username = currentUser != null ? currentUser.getUsername() : "system";

        String isEdit = request.getParameter("isEdit");
        if ("true".equals(isEdit)) {
            patientDAO.update(patient, username);
        } else {
            patientDAO.insert(patient, username);
        }

        response.sendRedirect(request.getContextPath() + "/patients");
    }
}
