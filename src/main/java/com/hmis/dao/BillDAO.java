package com.hmis.dao;

import com.hmis.model.Bill;
import com.hmis.util.DBConnection;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO class for billing and payments.
 */
public class BillDAO {

    public List<Bill> getAllBills() throws SQLException {
        List<Bill> list = new ArrayList<>();
        String sql = "SELECT b.id, b.bill_code, b.patient_id, p.full_name AS patient_name, b.appointment_id, " +
                "b.amount, b.tax, b.discount, b.total_amount, b.payment_status, b.payment_method " +
                "FROM bills b JOIN patients p ON b.patient_id = p.id ORDER BY b.id DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapBill(rs));
            }
        }
        return list;
    }

    public boolean create(Bill bill) throws SQLException {
        String sql = "INSERT INTO bills(bill_code, patient_id, appointment_id, amount, tax, discount, total_amount, payment_status, payment_method) " +
                "VALUES(?,?,?,?,?,?,?,?,?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, bill.getBillCode());
            ps.setInt(2, bill.getPatientId());
            if (bill.getAppointmentId() == null || bill.getAppointmentId() == 0) {
                ps.setNull(3, java.sql.Types.INTEGER);
            } else {
                ps.setInt(3, bill.getAppointmentId());
            }
            ps.setBigDecimal(4, bill.getAmount());
            ps.setBigDecimal(5, bill.getTax());
            ps.setBigDecimal(6, bill.getDiscount());
            ps.setBigDecimal(7, bill.getTotalAmount());
            ps.setString(8, bill.getPaymentStatus());
            ps.setString(9, bill.getPaymentMethod());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean updatePayment(int id, String status, String method) throws SQLException {
        String sql = "UPDATE bills SET payment_status=?, payment_method=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setString(2, method);
            ps.setInt(3, id);
            return ps.executeUpdate() > 0;
        }
    }

    public BigDecimal getTotalRevenue() throws SQLException {
        String sql = "SELECT COALESCE(SUM(total_amount), 0) AS revenue FROM bills WHERE payment_status = 'PAID'";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getBigDecimal("revenue");
            }
        }
        return BigDecimal.ZERO;
    }

    private Bill mapBill(ResultSet rs) throws SQLException {
        Bill bill = new Bill();
        bill.setId(rs.getInt("id"));
        bill.setBillCode(rs.getString("bill_code"));
        bill.setPatientId(rs.getInt("patient_id"));
        bill.setPatientName(rs.getString("patient_name"));
        int appointmentId = rs.getInt("appointment_id");
        bill.setAppointmentId(rs.wasNull() ? null : appointmentId);
        bill.setAmount(rs.getBigDecimal("amount"));
        bill.setTax(rs.getBigDecimal("tax"));
        bill.setDiscount(rs.getBigDecimal("discount"));
        bill.setTotalAmount(rs.getBigDecimal("total_amount"));
        bill.setPaymentStatus(rs.getString("payment_status"));
        bill.setPaymentMethod(rs.getString("payment_method"));
        return bill;
    }
}
