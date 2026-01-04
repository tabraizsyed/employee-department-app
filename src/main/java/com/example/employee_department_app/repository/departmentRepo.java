package com.example.employee_department_app.repository;

import com.example.employee_department_app.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface departmentRepo extends JpaRepository<Department, Integer> {
}
