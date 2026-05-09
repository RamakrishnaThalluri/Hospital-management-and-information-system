package com.hmis.servlet;

import com.hmis.dao.BillDAO;
import com.hmis.dao.PatientDAO;
import com.hmis.model.Bill;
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
 * Handles billing management and payment updates.
 */
@WebServlet("/billing")
public class BillingServlet extends HttpServlet {
    private final BillDAO billDAO = new BillDAO();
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
                BigDecimal amount = new BigDecimal(req.getParameter("amount"));
                BigDecimal tax = new BigDecimal(req.getParameter("tax"));
                BigDecimal discount = new BigDecimal(req.getParameter("discount"));
                BigDecimal total = amount.add(tax).subtract(discount);

                Bill bill = new Bill();
                bill.setBillCode("B-" + DateTimeFormatter.ofPattern("yyyyMMddHHmmss").format(LocalDateTime.now()));
                bill.setPatientId(Integer.parseInt(req.getParameter("patientId")));
                String appointmentId = req.getParameter("appointmentId");
                bill.setAppointmentId((appointmentId == null || appointmentId.isBlank()) ? null : Integer.parseInt(appointmentId));
                bill.setAmount(amount);
                bill.setTax(tax);
                bill.setDiscount(discount);
                bill.setTotalAmount(total);
                bill.setPaymentStatus(req.getParameter("paymentStatus"));
                bill.setPaymentMethod(req.getParameter("paymentMethod"));
                billDAO.create(bill);
            } else if ("payment".equals(action)) {
                billDAO.updatePayment(
                        Integer.parseInt(req.getParameter("id")),
                        req.getParameter("paymentStatus"),
                        req.getParameter("paymentMethod")
                );
            }
            resp.sendRedirect(req.getContextPath() + "/billing");
        } catch (SQLException ex) {
            req.setAttribute("error", "Billing operation failed: " + ex.getMessage());
            loadPage(req, resp);
        }
    }

    private void loadPage(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            req.setAttribute("bills", billDAO.getAllBills());
            req.setAttribute("patientsDropdown", patientDAO.getPatientsForDropdown());
            req.setAttribute("totalRevenue", billDAO.getTotalRevenue());
        } catch (SQLException ex) {
            req.setAttribute("error", "Unable to load billing page: " + ex.getMessage());
        }
        req.getRequestDispatcher("/WEB-INF/views/billing.jsp").forward(req, resp);
    }
}
