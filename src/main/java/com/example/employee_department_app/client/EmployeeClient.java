package com.example.employee_department_app.client;

import com.example.employee_department_app.entity.employee;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;

public class EmployeeClient {

    public static void main(String[] args){
        RestTemplate resttemplate = new RestTemplate();

        employee[] employees = resttemplate.getForObject("http://localhost:8080/employees", employee[].class);

        Arrays.asList(employees).forEach(e->System.out.println(e.getEmployeeName()));
    }
}
