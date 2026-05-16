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
        DashboardDAO dao = new DashboardDAO();
        request.setAttribute("totalPatients", dao.getTotalPatients());
        request.setAttribute("totalDoctors", dao.getTotalDoctors());
        request.setAttribute("totalPrescriptions", dao.getTotalPrescriptions());
        request.setAttribute("totalMedicines", dao.getTotalMedicines());
        
        request.getRequestDispatcher("/views/home.jsp").forward(request, response);
    }
}
