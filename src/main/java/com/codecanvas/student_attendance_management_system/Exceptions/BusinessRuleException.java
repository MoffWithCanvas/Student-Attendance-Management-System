package com.codecanvas.student_attendance_management_system.Exceptions;

public class BusinessRuleException extends RuntimeException{
    public BusinessRuleException(String message){
        super(message);
    }
}
