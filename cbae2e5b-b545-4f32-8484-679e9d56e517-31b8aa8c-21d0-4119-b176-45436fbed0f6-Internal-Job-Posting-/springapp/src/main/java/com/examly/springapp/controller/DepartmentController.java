package com.examly.springapp.controller;

import com.examly.springapp.model.Department;
import com.examly.springapp.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    // Day8_testAddDepartment
    @PostMapping
    public ResponseEntity<Department> addDepartment(@RequestBody Department department) {
        Department created = departmentService.addDepartment(department);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    // Day8_testGetAllDepartments
    @GetMapping
    public List<Department> getAllDepartments() {
        return departmentService.getAllDepartments();
    }

    // Day8_testGetDepartmentById
    @GetMapping("/{id}")
    public Department getDepartmentById(@PathVariable Long id) {
        return departmentService.getDepartmentById(id);
    }

    // Day8_testUpdateDepartment
    @PutMapping("/{id}")
    public Department updateDepartment(
            @PathVariable Long id,
            @RequestBody Department department) {

        return departmentService.updateDepartment(id, department);
    }

    // Day9 - Pagination endpoint
    @GetMapping("/page/{pageNumber}/{pageSize}")
    public Page<Department> getDepartmentsPaginated(
            @PathVariable int pageNumber,
            @PathVariable int pageSize) {
        return departmentService.getDepartmentsPaginated(pageNumber, pageSize);
    }
}
