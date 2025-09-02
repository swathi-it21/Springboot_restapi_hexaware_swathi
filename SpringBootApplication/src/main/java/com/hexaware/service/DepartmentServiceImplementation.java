package com.hexaware.service;

import com.hexaware.entity.Department;
import com.hexaware.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentServiceImplementation implements DepartmentService {

    private DepartmentRepository departmentRepo;

    public DepartmentServiceImplementation(DepartmentRepository departmentRepo) {
        this.departmentRepo = departmentRepo;
    }

    @Override
    public Department createDepartment(Department dept) {
        return departmentRepo.save(dept);
    }

    @Override
    public List<Department> getAllDepartments() {
        return departmentRepo.findAll();
    }

    @Override
    public Department getDepartmentById(int id) {
        Optional<Department> dept = departmentRepo.findById(id);
        return dept.orElse(null); // or throw exception if you prefer
    }

    @Override
    public void deleteDepartment(int id) {
        departmentRepo.deleteById(id);
    }

    @Override
    public Department updateDepartment(int id, Department dept) {
        Optional<Department> existingDept = departmentRepo.findById(id);
        if (existingDept.isPresent()) {
            Department updateDept = existingDept.get();
            updateDept.setDepartmentName(dept.getDepartmentName());
            return departmentRepo.save(updateDept);
        }
        return null;
    }




}
