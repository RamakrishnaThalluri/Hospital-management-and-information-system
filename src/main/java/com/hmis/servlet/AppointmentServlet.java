package com.hmis.servlet;

import com.hmis.dao.AppointmentDAO;
import com.hmis.dao.DoctorDAO;
import com.hmis.dao.PatientDAO;
import com.hmis.model.Appointment;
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
 * Handles appointment scheduling and updates.
 */
@WebServlet("/appointments")
public class AppointmentServlet extends HttpServlet {
    private final AppointmentDAO appointmentDAO = new AppointmentDAO();
    private final PatientDAO patientDAO = new PatientDAO();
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
                Appointment appointment = new Appointment();
                appointment.setAppointmentCode("A-" + DateTimeFormatter.ofPattern("yyyyMMddHHmmss").format(LocalDateTime.now()));
                appointment.setPatientId(Integer.parseInt(req.getParameter("patientId")));
                appointment.setDoctorId(Integer.parseInt(req.getParameter("doctorId")));
                appointment.setAppointmentDate(req.getParameter("appointmentDate"));
                appointment.setAppointmentTime(req.getParameter("appointmentTime"));
                appointment.setReason(req.getParameter("reason"));
                appointment.setStatus("SCHEDULED");
                appointmentDAO.create(appointment);
            } else if ("status".equals(action)) {
                appointmentDAO.updateStatus(Integer.parseInt(req.getParameter("id")), req.getParameter("status"));
            } else if ("delete".equals(action)) {
                appointmentDAO.delete(Integer.parseInt(req.getParameter("id")));
            }
            resp.sendRedirect(req.getContextPath() + "/appointments");
        } catch (SQLException ex) {
            req.setAttribute("error", "Appointment operation failed: " + ex.getMessage());
            loadPage(req, resp);
        }
    }

    private void loadPage(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            req.setAttribute("appointments", appointmentDAO.getAllAppointments());
            req.setAttribute("patientsDropdown", patientDAO.getPatientsForDropdown());
            req.setAttribute("doctorsDropdown", doctorDAO.getDoctorsForDropdown());
        } catch (SQLException ex) {
            req.setAttribute("error", "Unable to load appointments page: " + ex.getMessage());
        }
        req.getRequestDispatcher("/WEB-INF/views/appointments.jsp").forward(req, resp);
    }
}
