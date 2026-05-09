package com.hmis.servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * Logs out patient portal users.
 */
@WebServlet("/patient-logout")
public class PatientLogoutServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        if (req.getSession(false) != null) {
            req.getSession(false).removeAttribute("loggedInPatient");
        }
        resp.sendRedirect(req.getContextPath() + "/patient-login.jsp");
    }
}
