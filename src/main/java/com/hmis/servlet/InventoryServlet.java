package com.hmis.servlet;

import com.hmis.dao.InventoryDAO;
import com.hmis.model.InventoryItem;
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
 * Handles inventory CRUD and stock updates.
 */
@WebServlet("/inventory")
public class InventoryServlet extends HttpServlet {
    private final InventoryDAO inventoryDAO = new InventoryDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        loadPage(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        String action = req.getParameter("action");
        try {
            if ("add".equals(action)) {
                InventoryItem item = new InventoryItem();
                item.setItemCode("I-" + DateTimeFormatter.ofPattern("yyyyMMddHHmmss").format(LocalDateTime.now()));
                item.setItemName(req.getParameter("itemName"));
                item.setCategory(req.getParameter("category"));
                item.setQuantity(Integer.parseInt(req.getParameter("quantity")));
                item.setUnitPrice(new BigDecimal(req.getParameter("unitPrice")));
                item.setSupplier(req.getParameter("supplier"));
                item.setExpiryDate(req.getParameter("expiryDate"));
                item.setReorderLevel(Integer.parseInt(req.getParameter("reorderLevel")));
                inventoryDAO.create(item);
            } else if ("stock".equals(action)) {
                inventoryDAO.updateStock(Integer.parseInt(req.getParameter("id")), Integer.parseInt(req.getParameter("quantity")));
            } else if ("delete".equals(action)) {
                inventoryDAO.delete(Integer.parseInt(req.getParameter("id")));
            }
            resp.sendRedirect(req.getContextPath() + "/inventory");
        } catch (SQLException ex) {
            req.setAttribute("error", "Inventory operation failed: " + ex.getMessage());
            loadPage(req, resp);
        }
    }

    private void loadPage(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            req.setAttribute("items", inventoryDAO.getAllItems());
        } catch (SQLException ex) {
            req.setAttribute("error", "Unable to load inventory page: " + ex.getMessage());
        }
        req.getRequestDispatcher("/WEB-INF/views/inventory.jsp").forward(req, resp);
    }
}
