package com.example.employee_department_app.repository;

import com.example.employee_department_app.entity.employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface employeeRepo extends JpaRepository<employee, Integer> {
}
