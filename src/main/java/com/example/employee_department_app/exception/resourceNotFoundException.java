package com.example.employee_department_app.exception;

public class resourceNotFoundException extends RuntimeException{
    public resourceNotFoundException(String msg){
        super(msg);
    }
}
