package org.example.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import org.example.service.EmployeeService;
import java.io.IOException;

public class DashboardServlet extends HttpServlet {
    private final EmployeeService service = new EmployeeService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        requireLogin(req, resp);
        if (resp.isCommitted()) return;
        try {
            req.setAttribute("employeeCount", service.getEmployeeCount());
            req.getRequestDispatcher("/WEB-INF/views/dashboard.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException("Unable to load dashboard.", e);
        }
    }

    private void requireLogin(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("loggedInUser") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
        }
    }
}
