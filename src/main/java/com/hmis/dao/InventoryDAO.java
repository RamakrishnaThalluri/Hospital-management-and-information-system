package com.hmis.dao;

import com.hmis.model.InventoryItem;
import com.hmis.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO class for inventory item tracking.
 */
public class InventoryDAO {

    public List<InventoryItem> getAllItems() throws SQLException {
        List<InventoryItem> list = new ArrayList<>();
        String sql = "SELECT id, item_code, item_name, category, quantity, unit_price, supplier, expiry_date, reorder_level FROM inventory_items ORDER BY id DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                InventoryItem item = new InventoryItem();
                item.setId(rs.getInt("id"));
                item.setItemCode(rs.getString("item_code"));
                item.setItemName(rs.getString("item_name"));
                item.setCategory(rs.getString("category"));
                item.setQuantity(rs.getInt("quantity"));
                item.setUnitPrice(rs.getBigDecimal("unit_price"));
                item.setSupplier(rs.getString("supplier"));
                java.sql.Date exp = rs.getDate("expiry_date");
                item.setExpiryDate(exp == null ? "" : exp.toString());
                item.setReorderLevel(rs.getInt("reorder_level"));
                list.add(item);
            }
        }
        return list;
    }

    public boolean create(InventoryItem item) throws SQLException {
        String sql = "INSERT INTO inventory_items(item_code, item_name, category, quantity, unit_price, supplier, expiry_date, reorder_level) VALUES(?,?,?,?,?,?,?,?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, item.getItemCode());
            ps.setString(2, item.getItemName());
            ps.setString(3, item.getCategory());
            ps.setInt(4, item.getQuantity());
            ps.setBigDecimal(5, item.getUnitPrice());
            ps.setString(6, item.getSupplier());
            if (item.getExpiryDate() == null || item.getExpiryDate().isBlank()) {
                ps.setNull(7, java.sql.Types.DATE);
            } else {
                ps.setDate(7, java.sql.Date.valueOf(item.getExpiryDate()));
            }
            ps.setInt(8, item.getReorderLevel());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean updateStock(int id, int quantity) throws SQLException {
        String sql = "UPDATE inventory_items SET quantity=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, quantity);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM inventory_items WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}
