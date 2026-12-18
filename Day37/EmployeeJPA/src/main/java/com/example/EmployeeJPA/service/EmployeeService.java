package com.example.EmployeeJPA.service;

import com.example.EmployeeJPA.dto.EmployeeRequest;
import com.example.EmployeeJPA.entity.Employee;
import com.example.EmployeeJPA.entity.Department;

import com.example.EmployeeJPA.repository.EmployeeRepository;
import com.example.EmployeeJPA.repository.DepartmentRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public EmployeeService(
            EmployeeRepository employeeRepository,
            DepartmentRepository departmentRepository) {

        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found"));
    }

    public Employee addEmployee(EmployeeRequest request) {

        Department department = departmentRepository
                .findById(request.getDepartmentId())
                .orElseThrow(() ->
                        new RuntimeException("Department not found"));

        Employee employee = new Employee();

        employee.setName(request.getName());
        employee.setEmail(request.getEmail());
        employee.setSalary(request.getSalary());
        employee.setDepartment(department);

        return employeeRepository.save(employee);
    }

    public Employee updateEmployee(Long id, Employee updated) {

        Employee employee = getEmployeeById(id);

        Department department = departmentRepository
                .findById(updated.getDepartment().getId())
                .orElseThrow(() ->
                        new RuntimeException("Department not found"));

        employee.setName(updated.getName());
        employee.setEmail(updated.getEmail());
        employee.setSalary(updated.getSalary());
        employee.setDepartment(department);

        return employeeRepository.save(employee);
    }

    public void deleteEmployee(Long id) {

        Employee employee = getEmployeeById(id);

        employeeRepository.delete(employee);
    }
}
