package org.example.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import org.example.service.EmployeeService;
import java.io.IOException;

public class EmployeeListServlet extends HttpServlet {
    private final EmployeeService service = new EmployeeService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if (!isLoggedIn(req)) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        try {
            req.setAttribute("employees", service.getAllEmployees());
            req.getRequestDispatcher("/WEB-INF/views/employee-list.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException("Unable to load employees.", e);
        }
    }

    private boolean isLoggedIn(HttpServletRequest req) {
        HttpSession session = req.getSession(false);
        return session != null && session.getAttribute("loggedInUser") != null;
    }
}
