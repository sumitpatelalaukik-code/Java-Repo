package org.example.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import org.example.service.EmployeeService;

import java.io.IOException;

public class LoginServlet extends HttpServlet {
    private final EmployeeService service = new EmployeeService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        try {
            if (service.login(username, password)) {
                HttpSession session = req.getSession(true);
                session.setAttribute("loggedInUser", username.trim());
                resp.sendRedirect(req.getContextPath() + "/dashboard");
            } else {
                req.setAttribute("error", "Invalid username or password.");
                req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            throw new ServletException("Unable to process login.", e);
        }
    }
}
