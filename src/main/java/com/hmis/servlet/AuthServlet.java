package com.hmis.servlet;

import com.hmis.dao.UserDAO;
import com.hmis.model.User;
import com.hmis.util.PasswordUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

/**
 * Handles login and registration requests.
 */
@WebServlet("/auth")
public class AuthServlet extends HttpServlet {
    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("register".equals(action)) {
            register(req, resp);
        } else {
            login(req, resp);
        }
    }

    private void login(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        try {
            User user = userDAO.findByEmail(email);
            if (user != null && user.getPasswordHash().equals(PasswordUtil.sha256(password))) {
                req.getSession(true).setAttribute("loggedInUser", user);
                resp.sendRedirect(req.getContextPath() + "/dashboard");
                return;
            }
            req.setAttribute("error", "Invalid email or password.");
        } catch (SQLException ex) {
            req.setAttribute("error", "Database error during login: " + ex.getMessage());
        }
        req.getRequestDispatcher("/login.jsp").forward(req, resp);
    }

    private void register(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        User user = new User();
        user.setFullName(req.getParameter("fullName"));
        user.setEmail(req.getParameter("email"));
        user.setPasswordHash(PasswordUtil.sha256(req.getParameter("password")));
        user.setRole("ADMIN");

        try {
            boolean created = userDAO.createUser(user);
            if (created) {
                req.setAttribute("success", "Registration successful. Please login.");
                req.getRequestDispatcher("/login.jsp").forward(req, resp);
                return;
            }
            req.setAttribute("error", "Unable to register user.");
        } catch (SQLException ex) {
            req.setAttribute("error", "Registration failed: " + ex.getMessage());
        }
        req.getRequestDispatcher("/register.jsp").forward(req, resp);
    }
}
