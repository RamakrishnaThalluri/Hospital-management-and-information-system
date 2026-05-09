package com.hmis.filter;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * Filter to protect HMIS pages and redirect unauthenticated users.
 */
@WebFilter("/*")
public class AuthFilter extends HttpFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) {
        // No special initialization required.
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        String uri = req.getRequestURI();
        String context = req.getContextPath();

        String path = uri.substring(context.length());

        boolean isPublic = uri.endsWith("login.jsp")
                || uri.endsWith("patient-login.jsp")
                || uri.contains("/auth")
                || uri.contains("/patient-auth")
                || uri.contains("/assets/")
                || uri.endsWith("register.jsp")
                || uri.endsWith("patient-register.jsp");

        boolean adminLoggedIn = req.getSession(false) != null
                && req.getSession(false).getAttribute("loggedInUser") != null;
        boolean patientLoggedIn = req.getSession(false) != null
                && req.getSession(false).getAttribute("loggedInPatient") != null;

        boolean adminPath = path.startsWith("/dashboard")
                || path.startsWith("/patients")
                || path.startsWith("/doctors")
                || path.startsWith("/appointments")
                || path.startsWith("/billing")
                || path.startsWith("/inventory")
                || path.startsWith("/reports")
                || path.startsWith("/logout");

        boolean patientPath = path.startsWith("/patient-portal")
                || path.startsWith("/patient-logout");

        if (isPublic || uri.equals(context + "/")) {
            chain.doFilter(request, response);
        } else if (adminPath && adminLoggedIn) {
            chain.doFilter(request, response);
        } else if (patientPath && patientLoggedIn) {
            chain.doFilter(request, response);
        } else {
            if (patientPath) {
                resp.sendRedirect(context + "/patient-login.jsp");
            } else {
                resp.sendRedirect(context + "/login.jsp");
            }
        }
    }

    @Override
    public void destroy() {
        // No cleanup required.
    }
}
