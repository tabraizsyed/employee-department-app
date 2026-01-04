package com.example.employee_department_app.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "employees")
public class employee {

    @Id
    @Column(name = "employee_number")
    private Integer employeeNumber;

    private String employeeName;
    private Integer salary;

    public employee(){

    }

    public employee(String employeeName, Integer salary){
        this.employeeName = employeeName;
        this.salary = salary;
    }

    public employee(Integer employeeNumber, String employeeName, Integer salary){
        this.employeeNumber = employeeNumber;
        this.employeeName = employeeName;
        this.salary = salary;
    }
    @ManyToOne
    @JoinColumn(name ="department_no")
    @JsonBackReference
    private Department department;


    public Integer getEmployeeNumber() {
        return employeeNumber;
    }

    public void setEmployeeNumber(Integer employeeNumber) {
        this.employeeNumber = employeeNumber;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public Integer getSalary() {
        return salary;
    }

    public void setSalary(Integer salary) {
        this.salary = salary;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}
