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
        String action = request.getParameter("action");
        if (action == null) {
            action = "list";
        }

        switch (action) {
            case "add":
                request.getRequestDispatcher("/views/medicine-form.jsp").forward(request, response);
                break;
            case "edit":
                String id = request.getParameter("id");
                Medicine m = medicineDAO.getById(id);
                request.setAttribute("medicine", m);
                request.getRequestDispatcher("/views/medicine-form.jsp").forward(request, response);
                break;
            case "delete":
                String deleteId = request.getParameter("id");
                medicineDAO.delete(deleteId);
                response.sendRedirect(request.getContextPath() + "/medicines");
                break;
            default:
                request.setAttribute("medicines", medicineDAO.getAll());
                request.getRequestDispatcher("/views/medicine-list.jsp").forward(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String id = request.getParameter("id");
        String name = request.getParameter("name");
        String unit = request.getParameter("unit");
        String priceStr = request.getParameter("price");
        boolean active = request.getParameter("active") != null;

        double price = 0;
        try {
            price = Double.parseDouble(priceStr);
        } catch(Exception e) {}

        Medicine m = new Medicine();
        m.setId(id);
        m.setName(name);
        m.setUnit(unit);
        m.setPrice(price);
        m.setActive(active);
        m.setNote(request.getParameter("note"));

        User currentUser = (User) request.getSession().getAttribute("LOGIN_USER");
        String username = currentUser != null ? currentUser.getUsername() : "system";

        String isEdit = request.getParameter("isEdit");
        if ("true".equals(isEdit)) {
            medicineDAO.update(m, username);
        } else {
            medicineDAO.insert(m, username);
        }

        response.sendRedirect(request.getContextPath() + "/medicines");
    }
}
