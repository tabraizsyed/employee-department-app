package com.example.employee_department_app.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "departments")
public class Department {

    @Id
    @Column(name = "department_no")
    private Integer departmentNo;

    private String departmentName;
    private String departmentLocation;


    public Department(){

    }
    public Department(String departmentName, String departmentLocation){
        this.departmentName = departmentName;
        this.departmentLocation = departmentLocation;
    }

    public Department(Integer departmentNo, String departmentName, String departmentLocation){
        this.departmentNo = departmentNo;
        this.departmentName = departmentName;
        this.departmentLocation = departmentLocation;
    }
    @OneToMany(mappedBy= "department", cascade =CascadeType.ALL)
    @JsonManagedReference
    private List<employee> employees;

    public Integer getDepartmentNo() {
        return departmentNo;
    }

    public void setDepartmentNo(Integer departmentNo) {
        this.departmentNo = departmentNo;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public String getDepartmentLocation() {
        return departmentLocation;
    }

    public void setDepartmentLocation(String departmentLocation) {
        this.departmentLocation = departmentLocation;
    }

    public List<employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<employee> employees) {
        this.employees = employees;
    }
}
