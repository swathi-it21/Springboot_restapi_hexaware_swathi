package com.hexaware.service;

import com.hexaware.entity.Department;

import java.util.List;

public interface DepartmentService {
    Department createDepartment(Department dept);
    List<Department> getAllDepartments();
    Department getDepartmentById(int id);
    void deleteDepartment(int id);
    Department updateDepartment(int id, Department dept);
}
