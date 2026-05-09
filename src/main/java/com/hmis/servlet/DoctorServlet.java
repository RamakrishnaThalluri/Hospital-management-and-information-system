package com.hmis.servlet;

import com.hmis.dao.DoctorDAO;
import com.hmis.model.Doctor;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Handles doctor management actions.
 */
@WebServlet("/doctors")
public class DoctorServlet extends HttpServlet {
    private final DoctorDAO doctorDAO = new DoctorDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        loadPage(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        String action = req.getParameter("action");
        try {
            if ("add".equals(action)) {
                Doctor doctor = readDoctor(req);
                doctor.setDoctorCode("D-" + DateTimeFormatter.ofPattern("yyyyMMddHHmmss").format(LocalDateTime.now()));
                doctorDAO.create(doctor);
            } else if ("update".equals(action)) {
                Doctor doctor = readDoctor(req);
                doctor.setId(Integer.parseInt(req.getParameter("id")));
                doctorDAO.update(doctor);
            } else if ("delete".equals(action)) {
                doctorDAO.delete(Integer.parseInt(req.getParameter("id")));
            }
            resp.sendRedirect(req.getContextPath() + "/doctors");
        } catch (SQLException ex) {
            req.setAttribute("error", "Doctor operation failed: " + ex.getMessage());
            loadPage(req, resp);
        }
    }

    private Doctor readDoctor(HttpServletRequest req) {
        Doctor doctor = new Doctor();
        doctor.setFullName(req.getParameter("fullName"));
        doctor.setSpecialization(req.getParameter("specialization"));
        doctor.setPhone(req.getParameter("phone"));
        doctor.setEmail(req.getParameter("email"));
        doctor.setConsultationFee(new BigDecimal(req.getParameter("consultationFee")));
        doctor.setAvailability(req.getParameter("availability"));
        return doctor;
    }

    private void loadPage(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            req.setAttribute("doctors", doctorDAO.getAllDoctors());
        } catch (SQLException ex) {
            req.setAttribute("error", "Unable to load doctors: " + ex.getMessage());
        }
        req.getRequestDispatcher("/WEB-INF/views/doctors.jsp").forward(req, resp);
    }
}
