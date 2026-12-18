package com.example.EmployeeJPA.service;

import com.example.EmployeeJPA.entity.Department;
import com.example.EmployeeJPA.repository.DepartmentRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Department not found"));
    }

    public Department addDepartment(Department department) {
        return departmentRepository.save(department);
    }

    public Department updateDepartment(Long id, Department updated) {

        Department department = getDepartmentById(id);

        department.setName(updated.getName());
        department.setLocation(updated.getLocation());

        return departmentRepository.save(department);
    }

    public void deleteDepartment(Long id) {

        Department department = getDepartmentById(id);

        if (!department.getEmployees().isEmpty()) {
            throw new RuntimeException(
                    "Cannot delete department with employees"
            );
        }

        departmentRepository.delete(department);
    }
}
