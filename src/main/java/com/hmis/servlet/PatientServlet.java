package com.hmis.servlet;

import com.hmis.dao.PatientDAO;
import com.hmis.model.Patient;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Handles patient management actions (list/add/update/delete).
 */
@WebServlet("/patients")
public class PatientServlet extends HttpServlet {
    private final PatientDAO patientDAO = new PatientDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        loadPage(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        String action = req.getParameter("action");
        try {
            if ("add".equals(action)) {
                Patient patient = readPatient(req);
                patient.setPatientCode("P-" + DateTimeFormatter.ofPattern("yyyyMMddHHmmss").format(LocalDateTime.now()));
                patientDAO.create(patient);
            } else if ("update".equals(action)) {
                Patient patient = readPatient(req);
                patient.setId(Integer.parseInt(req.getParameter("id")));
                patientDAO.update(patient);
            } else if ("delete".equals(action)) {
                patientDAO.delete(Integer.parseInt(req.getParameter("id")));
            }
            resp.sendRedirect(req.getContextPath() + "/patients");
        } catch (SQLException ex) {
            req.setAttribute("error", "Patient operation failed: " + ex.getMessage());
            loadPage(req, resp);
        }
    }

    private Patient readPatient(HttpServletRequest req) {
        Patient patient = new Patient();
        patient.setFullName(req.getParameter("fullName"));
        patient.setGender(req.getParameter("gender"));
        patient.setAge(Integer.parseInt(req.getParameter("age")));
        patient.setPhone(req.getParameter("phone"));
        patient.setAddress(req.getParameter("address"));
        patient.setBloodGroup(req.getParameter("bloodGroup"));
        patient.setEmergencyContact(req.getParameter("emergencyContact"));
        return patient;
    }

    private void loadPage(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            req.setAttribute("patients", patientDAO.getAllPatients());
        } catch (SQLException ex) {
            req.setAttribute("error", "Unable to load patients: " + ex.getMessage());
        }
        req.getRequestDispatcher("/WEB-INF/views/patients.jsp").forward(req, resp);
    }
}
