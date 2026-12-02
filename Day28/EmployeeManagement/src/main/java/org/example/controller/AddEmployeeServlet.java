package org.example.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import org.example.service.EmployeeService;
import java.io.IOException;

public class AddEmployeeServlet extends HttpServlet {
    private final EmployeeService service = new EmployeeService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if (!isLoggedIn(req)) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        req.getRequestDispatcher("/WEB-INF/views/add-employee.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if (!isLoggedIn(req)) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        try {
            service.addEmployee(req.getParameter("name"), req.getParameter("email"),
                    req.getParameter("department"), req.getParameter("designation"),
                    req.getParameter("salary"));
            resp.sendRedirect(req.getContextPath() + "/employees?message=added");
        } catch (IllegalArgumentException e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/add-employee.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException("Unable to add employee. Check whether the email already exists.", e);
        }
    }

    private boolean isLoggedIn(HttpServletRequest req) {
        HttpSession session = req.getSession(false);
        return session != null && session.getAttribute("loggedInUser") != null;
    }
}
