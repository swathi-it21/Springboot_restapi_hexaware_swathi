package com.hexaware.controller;

import com.hexaware.entity.Department;
import com.hexaware.service.DepartmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/department")
public class DepartmentController {

    private DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        super();
        this.departmentService = departmentService;
    }

    @PostMapping
    public ResponseEntity<Department> createDepartment(@RequestBody Department dept) {
        Department savedDept = departmentService.createDepartment(dept);
        return new ResponseEntity<>(savedDept, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Department>> getAllDepartments() {
        List<Department> depts = departmentService.getAllDepartments();
        return new ResponseEntity<>(depts, HttpStatus.OK);
    }

    @GetMapping("{id}")
    public ResponseEntity<Department> getDepartmentById(@PathVariable("id") int id) {
        Department dept = departmentService.getDepartmentById(id);
        if (dept != null) {
            return new ResponseEntity<>(dept, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteDepartment(@PathVariable("id") int id) {
        departmentService.deleteDepartment(id);
        return new ResponseEntity<>("Department deleted successfully!", HttpStatus.OK);
    }

    @PutMapping("{id}")
    public ResponseEntity<Department> updateDepartment(@PathVariable("id") int id,
                                                       @RequestBody Department dept) {
        Department updatedDept = departmentService.updateDepartment(id, dept);
        if (updatedDept != null) {
            return new ResponseEntity<>(updatedDept, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }


}
