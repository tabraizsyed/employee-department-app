package com.example.employee_department_app.controller;

import com.example.employee_department_app.entity.employee;
import com.example.employee_department_app.service.employeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class employeeController {

    @Autowired
    private employeeService service;

    @GetMapping
    public List<employee> getAll(){
        return service.getAllEmployees();
    }

    @PostMapping
    public employee save(@RequestBody employee employee){
        return service.saveEmployee(employee);
    }

    @GetMapping("/{id}")
    public employee getById(@PathVariable Integer id){
        return service.getEmployee(id);
    }
}
