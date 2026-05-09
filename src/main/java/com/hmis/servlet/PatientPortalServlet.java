package com.hmis.servlet;

import com.hmis.dao.AppointmentDAO;
import com.hmis.dao.DoctorDAO;
import com.hmis.model.Appointment;
import com.hmis.model.PatientUser;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Patient portal where patients can book and view their appointments.
 */
@WebServlet("/patient-portal")
public class PatientPortalServlet extends HttpServlet {
    private final DoctorDAO doctorDAO = new DoctorDAO();
    private final AppointmentDAO appointmentDAO = new AppointmentDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        loadPortal(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        PatientUser patientUser = (PatientUser) req.getSession().getAttribute("loggedInPatient");
        if (patientUser == null) {
            resp.sendRedirect(req.getContextPath() + "/patient-login.jsp");
            return;
        }

        try {
            Appointment appointment = new Appointment();
            appointment.setAppointmentCode("AP-" + DateTimeFormatter.ofPattern("yyyyMMddHHmmss").format(LocalDateTime.now()));
            appointment.setPatientId(patientUser.getPatientId());
            appointment.setDoctorId(Integer.parseInt(req.getParameter("doctorId")));
            appointment.setAppointmentDate(req.getParameter("appointmentDate"));
            appointment.setAppointmentTime(req.getParameter("appointmentTime"));
            appointment.setReason(req.getParameter("reason"));
            appointment.setStatus("SCHEDULED");

            appointmentDAO.create(appointment);
            req.setAttribute("success", "Appointment booked successfully.");
        } catch (SQLException ex) {
            req.setAttribute("error", "Unable to book appointment: " + ex.getMessage());
        }
        loadPortal(req, resp);
    }

    private void loadPortal(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        PatientUser patientUser = (PatientUser) req.getSession().getAttribute("loggedInPatient");
        if (patientUser == null) {
            resp.sendRedirect(req.getContextPath() + "/patient-login.jsp");
            return;
        }

        try {
            req.setAttribute("doctorsDropdown", doctorDAO.getDoctorsForDropdown());
            List<Appointment> appointments = appointmentDAO.getAppointmentsByPatientId(patientUser.getPatientId());
            req.setAttribute("appointments", appointments);
            req.setAttribute("appointmentsCount", appointments.size());
        } catch (SQLException ex) {
            req.setAttribute("error", "Unable to load patient portal data: " + ex.getMessage());
        }
        req.getRequestDispatcher("/WEB-INF/views/patient-portal.jsp").forward(req, resp);
    }
}
