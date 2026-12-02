package org.example.service;

import org.example.dao.EmployeeDAO;
import org.example.model.Employee;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

public class EmployeeService {
    private final EmployeeDAO employeeDAO = new EmployeeDAO();

    public boolean login(String username, String password) throws SQLException {
        return username != null && password != null
                && !username.isBlank() && !password.isBlank()
                && employeeDAO.validateUser(username.trim(), password);
    }

    public List<Employee> getAllEmployees() throws SQLException {
        return employeeDAO.findAll();
    }

    public Employee getEmployee(int id) throws SQLException {
        if (id <= 0) throw new IllegalArgumentException("Invalid employee ID.");
        return employeeDAO.findById(id);
    }

    public int getEmployeeCount() throws SQLException {
        return employeeDAO.countEmployees();
    }

    public void addEmployee(String name, String email, String department,
                            String designation, String salaryText) throws SQLException {
        Employee employee = buildEmployee(0, name, email, department, designation, salaryText);
        employeeDAO.add(employee);
    }

    public void updateEmployee(int id, String name, String email, String department,
                               String designation, String salaryText) throws SQLException {
        if (id <= 0) throw new IllegalArgumentException("Invalid employee ID.");
        Employee employee = buildEmployee(id, name, email, department, designation, salaryText);
        employeeDAO.update(employee);
    }

    public void deleteEmployee(int id) throws SQLException {
        if (id <= 0) throw new IllegalArgumentException("Invalid employee ID.");
        employeeDAO.delete(id);
    }

    private Employee buildEmployee(int id, String name, String email, String department,
                                   String designation, String salaryText) {
        if (isBlank(name) || isBlank(email) || isBlank(department)
                || isBlank(designation) || isBlank(salaryText)) {
            throw new IllegalArgumentException("All fields are required.");
        }
        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException("Enter a valid email address.");
        }
        BigDecimal salary;
        try {
            salary = new BigDecimal(salaryText);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Salary must be a valid number.");
        }
        if (salary.signum() < 0) throw new IllegalArgumentException("Salary cannot be negative.");

        return new Employee(id, name.trim(), email.trim(), department.trim(),
                designation.trim(), salary);
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
