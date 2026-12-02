package org.example.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import org.example.model.Employee;
import org.example.service.EmployeeService;
import java.io.IOException;

public class EditEmployeeServlet extends HttpServlet {
    private final EmployeeService service = new EmployeeService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if (!isLoggedIn(req)) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        try {
            int id = Integer.parseInt(req.getParameter("id"));
            Employee employee = service.getEmployee(id);
            if (employee == null) {
                resp.sendRedirect(req.getContextPath() + "/employees?message=notfound");
                return;
            }
            req.setAttribute("employee", employee);
            req.getRequestDispatcher("/WEB-INF/views/edit-employee.jsp").forward(req, resp);
        } catch (IllegalArgumentException e) {
            resp.sendRedirect(req.getContextPath() + "/employees");
        } catch (Exception e) {
            throw new ServletException("Unable to load employee.", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if (!isLoggedIn(req)) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        try {
            int id = Integer.parseInt(req.getParameter("id"));
            service.updateEmployee(id, req.getParameter("name"), req.getParameter("email"),
                    req.getParameter("department"), req.getParameter("designation"),
                    req.getParameter("salary"));
            resp.sendRedirect(req.getContextPath() + "/employees?message=updated");
        } catch (IllegalArgumentException e) {
            req.setAttribute("error", e.getMessage());
            try {
                int id = Integer.parseInt(req.getParameter("id"));
                req.setAttribute("employee", service.getEmployee(id));
            } catch (Exception ignored) { }
            req.getRequestDispatcher("/WEB-INF/views/edit-employee.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException("Unable to update employee. Check whether the email already exists.", e);
        }
    }

    private boolean isLoggedIn(HttpServletRequest req) {
        HttpSession session = req.getSession(false);
        return session != null && session.getAttribute("loggedInUser") != null;
    }
}
