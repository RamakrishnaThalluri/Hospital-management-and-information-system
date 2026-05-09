package com.hmis.servlet;

import com.hmis.dao.PatientAuthDAO;
import com.hmis.model.PatientUser;
import com.hmis.util.PasswordUtil;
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
 * Handles patient registration and login for appointment booking.
 */
@WebServlet("/patient-auth")
public class PatientAuthServlet extends HttpServlet {
    private final PatientAuthDAO patientAuthDAO = new PatientAuthDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("register".equals(action)) {
            register(req, resp);
        } else {
            login(req, resp);
        }
    }

    private void register(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String patientCode = "PT-" + DateTimeFormatter.ofPattern("yyyyMMddHHmmss").format(LocalDateTime.now());
        String fullName = req.getParameter("fullName");
        String gender = req.getParameter("gender");
        int age = Integer.parseInt(req.getParameter("age"));
        String phone = req.getParameter("phone");
        String address = req.getParameter("address");
        String bloodGroup = req.getParameter("bloodGroup");
        String emergencyContact = req.getParameter("emergencyContact");
        String email = req.getParameter("email");
        String passwordHash = PasswordUtil.sha256(req.getParameter("password"));

        try {
            boolean created = patientAuthDAO.registerPatient(
                    patientCode,
                    fullName,
                    gender,
                    age,
                    phone,
                    address,
                    bloodGroup,
                    emergencyContact,
                    email,
                    passwordHash
            );
            if (created) {
                req.setAttribute("success", "Registration successful. Please login to book appointments.");
                req.getRequestDispatcher("/patient-login.jsp").forward(req, resp);
                return;
            }
            req.setAttribute("error", "Unable to register patient account.");
        } catch (SQLException ex) {
            req.setAttribute("error", "Patient registration failed: " + ex.getMessage());
        }
        req.getRequestDispatcher("/patient-register.jsp").forward(req, resp);
    }

    private void login(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String email = req.getParameter("email");
        String passwordHash = PasswordUtil.sha256(req.getParameter("password"));

        try {
            PatientUser patientUser = patientAuthDAO.login(email, passwordHash);
            if (patientUser != null) {
                req.getSession(true).setAttribute("loggedInPatient", patientUser);
                resp.sendRedirect(req.getContextPath() + "/patient-portal");
                return;
            }
            req.setAttribute("error", "Invalid patient email or password.");
        } catch (SQLException ex) {
            req.setAttribute("error", "Patient login failed: " + ex.getMessage());
        }
        req.getRequestDispatcher("/patient-login.jsp").forward(req, resp);
    }
}
