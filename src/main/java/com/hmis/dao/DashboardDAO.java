package com.hmis.dao;

import com.hmis.util.DBConnection;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

/**
 * DAO class for dashboard metrics and summary reporting.
 */
public class DashboardDAO {

    public Map<String, Object> getOverview() throws SQLException {
        Map<String, Object> map = new HashMap<>();
        map.put("patients", singleCount("SELECT COUNT(*) FROM patients"));
        map.put("doctors", singleCount("SELECT COUNT(*) FROM doctors"));
        map.put("appointments", singleCount("SELECT COUNT(*) FROM appointments"));
        map.put("pendingBills", singleCount("SELECT COUNT(*) FROM bills WHERE payment_status = 'PENDING'"));
        map.put("lowStock", singleCount("SELECT COUNT(*) FROM inventory_items WHERE quantity <= reorder_level"));
        map.put("revenue", getRevenue());
        return map;
    }

    private int singleCount(String sql) throws SQLException {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            return rs.next() ? rs.getInt(1) : 0;
        }
    }

    private BigDecimal getRevenue() throws SQLException {
        String sql = "SELECT COALESCE(SUM(total_amount), 0) FROM bills WHERE payment_status = 'PAID'";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            return rs.next() ? rs.getBigDecimal(1) : BigDecimal.ZERO;
        }
    }
}
