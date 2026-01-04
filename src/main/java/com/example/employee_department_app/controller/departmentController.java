package com.example.employee_department_app.controller;

import com.example.employee_department_app.entity.Department;
import com.example.employee_department_app.service.departmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departments")
public class departmentController {

    @Autowired
    private departmentService service;

    @GetMapping
    public List<Department> getAll(){
        return service.getAllDepartments();
    }

    @PostMapping
    public Department save(@RequestBody Department department){
        return service.saveDepartment(department);
    }

    @GetMapping("/{id}")
    public Department getById(@PathVariable Integer id){
        return service.getDepartment(id);
    }
}
