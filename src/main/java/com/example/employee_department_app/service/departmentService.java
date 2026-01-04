package com.example.employee_department_app.service;

import com.example.employee_department_app.entity.Department;
import com.example.employee_department_app.exception.resourceNotFoundException;
import com.example.employee_department_app.repository.departmentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class departmentService {

    @Autowired
    private departmentRepo repository;

    public List<Department> getAllDepartments(){
        return repository.findAll();
    }

    public Department getDepartment(Integer id){
        return repository.findById(id).orElseThrow(() -> new resourceNotFoundException("Department not found"));
    }

    public Department saveDepartment(Department dept){
        return repository.save(dept);
    }
}
