package com.example.employee_department_app.service;

import com.example.employee_department_app.entity.employee;
import com.example.employee_department_app.exception.resourceNotFoundException;
import com.example.employee_department_app.repository.employeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class employeeService {
    @Autowired
    private employeeRepo repository;

    public List<employee> getAllEmployees(){
        return repository.findAll();
    }

    public employee getEmployee(Integer id){
        return repository.findById(id).orElseThrow(() -> new resourceNotFoundException("Employee Not Found"));
    }

    public employee saveEmployee(employee emp){
        return repository.save(emp);
    }
}
