package com.khambenh.controllers;

import com.khambenh.dao.DiagnosisDAO;
import com.khambenh.dao.DoctorDAO;
import com.khambenh.dao.PatientDAO;
import com.khambenh.models.Diagnosis;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "DiagnosisServlet", urlPatterns = {"/diagnosis"})
public class DiagnosisServlet extends HttpServlet {
    private DiagnosisDAO diagnosisDAO = new DiagnosisDAO();
    private PatientDAO patientDAO = new PatientDAO();
    private DoctorDAO doctorDAO = new DoctorDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        if ("add".equals(action)) {
            request.setAttribute("patients", patientDAO.getAll());
            request.setAttribute("doctors", doctorDAO.getAll());
            request.getRequestDispatcher("/views/diagnosis-form.jsp").forward(request, response);
        } else if ("edit".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            request.setAttribute("diagnosis", diagnosisDAO.getById(id));
            request.setAttribute("patients", patientDAO.getAll());
            request.setAttribute("doctors", doctorDAO.getAll());
            request.getRequestDispatcher("/views/diagnosis-form.jsp").forward(request, response);
        } else if ("delete".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            diagnosisDAO.delete(id);
            response.sendRedirect(request.getContextPath() + "/diagnosis");
        } else {
            request.setAttribute("diagnoses", diagnosisDAO.getAll());
            request.getRequestDispatcher("/views/diagnosis-list.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        Diagnosis d = new Diagnosis();
        
        String idStr = request.getParameter("id");
        if (idStr != null && !idStr.isEmpty()) {
            d.setId(Integer.parseInt(idStr));
        }
        
        d.setPatientId(request.getParameter("patientId"));
        d.setDoctorId(request.getParameter("doctorId"));
        d.setDiagnosis(request.getParameter("diagnosis"));
        
        String isEdit = request.getParameter("isEdit");
        if ("true".equals(isEdit)) {
            diagnosisDAO.update(d);
        } else {
            diagnosisDAO.insert(d);
        }
        
        response.sendRedirect(request.getContextPath() + "/diagnosis");
    }
}
