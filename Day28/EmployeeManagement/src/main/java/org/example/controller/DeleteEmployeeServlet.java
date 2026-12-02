package org.example.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import org.example.service.EmployeeService;
import java.io.IOException;

public class DeleteEmployeeServlet extends HttpServlet {
    private final EmployeeService service = new EmployeeService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("loggedInUser") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        try {
            service.deleteEmployee(Integer.parseInt(req.getParameter("id")));
            resp.sendRedirect(req.getContextPath() + "/employees?message=deleted");
        } catch (Exception e) {
            throw new ServletException("Unable to delete employee.", e);
        }
    }
}
