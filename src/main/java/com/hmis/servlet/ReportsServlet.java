package com.hmis.servlet;

import com.hmis.dao.AppointmentDAO;
import com.hmis.dao.BillDAO;
import com.hmis.dao.DashboardDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

/**
 * Displays overall report data and lists for academic demonstration.
 */
@WebServlet("/reports")
public class ReportsServlet extends HttpServlet {
    private final DashboardDAO dashboardDAO = new DashboardDAO();
    private final AppointmentDAO appointmentDAO = new AppointmentDAO();
    private final BillDAO billDAO = new BillDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            req.setAttribute("overview", dashboardDAO.getOverview());
            req.setAttribute("appointments", appointmentDAO.getAllAppointments());
            req.setAttribute("bills", billDAO.getAllBills());
        } catch (SQLException ex) {
            req.setAttribute("error", "Unable to load reports: " + ex.getMessage());
        }
        req.getRequestDispatcher("/WEB-INF/views/reports.jsp").forward(req, resp);
    }
}
