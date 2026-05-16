package com.khambenh.controllers;

import com.khambenh.dao.DoctorDAO;
import com.khambenh.dao.MedicineDAO;
import com.khambenh.dao.PatientDAO;
import com.khambenh.dao.PrescriptionDAO;
import com.khambenh.models.Prescription;
import com.khambenh.models.PrescriptionDetail;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "PrescriptionServlet", urlPatterns = {"/prescriptions"})
public class PrescriptionServlet extends HttpServlet {
    private PrescriptionDAO prescriptionDAO = new PrescriptionDAO();
    private PatientDAO patientDAO = new PatientDAO();
    private DoctorDAO doctorDAO = new DoctorDAO();
    private MedicineDAO medicineDAO = new MedicineDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        if ("add".equals(action)) {
            request.setAttribute("patients", patientDAO.getAll());
            request.setAttribute("doctors", doctorDAO.getAll());
            request.setAttribute("medicines", medicineDAO.getAllActive());
            request.getRequestDispatcher("/views/prescription-form.jsp").forward(request, response);
        } else if ("edit".equals(action)) {
            String id = request.getParameter("id");
            request.setAttribute("prescription", prescriptionDAO.getById(id));
            request.setAttribute("patients", patientDAO.getAll());
            request.setAttribute("doctors", doctorDAO.getAll());
            request.setAttribute("medicines", medicineDAO.getAllActive());
            request.getRequestDispatcher("/views/prescription-form.jsp").forward(request, response);
        } else if ("delete".equals(action)) {
            String id = request.getParameter("id");
            prescriptionDAO.delete(id);
            response.sendRedirect(request.getContextPath() + "/prescriptions");
        } else if ("view".equals(action)) {
            String id = request.getParameter("id");
            request.setAttribute("prescription", prescriptionDAO.getById(id));
            request.getRequestDispatcher("/views/prescription-detail.jsp").forward(request, response);
        } else {
            request.setAttribute("prescriptions", prescriptionDAO.getAll());
            request.getRequestDispatcher("/views/prescription-list.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        
        Prescription p = new Prescription();
        
        String id = request.getParameter("id");
        String isEdit = request.getParameter("isEdit");
        
        if ("true".equals(isEdit) && id != null && !id.isEmpty()) {
            p.setId(id);
        } else {
            p.setId("TOA" + System.currentTimeMillis()); 
        }
        
        p.setPatientId(request.getParameter("patientId"));
        p.setDoctorId(request.getParameter("doctorId"));
        p.setNote(request.getParameter("note"));

        String[] medicineIds = request.getParameterValues("medicineId[]");
        String[] quantities = request.getParameterValues("quantity[]");
        String[] units = request.getParameterValues("unit[]");
        String[] usages = request.getParameterValues("usage[]");

        List<PrescriptionDetail> details = new ArrayList<>();
        if (medicineIds != null) {
            for (int i = 0; i < medicineIds.length; i++) {
                if (medicineIds[i] != null && !medicineIds[i].trim().isEmpty()) {
                    PrescriptionDetail d = new PrescriptionDetail();
                    d.setMedicineId(medicineIds[i]);
                    try {
                        d.setQuantity(Integer.parseInt(quantities[i]));
                    } catch(Exception e) { d.setQuantity(1); }
                    d.setUnit(units[i]);
                    d.setUsage(usages[i]);
                    details.add(d);
                }
            }
        }
        p.setDetails(details);
        
        if ("true".equals(isEdit)) {
            prescriptionDAO.update(p);
        } else {
            prescriptionDAO.insert(p);
        }
        
        response.sendRedirect(request.getContextPath() + "/prescriptions");
    }
}
