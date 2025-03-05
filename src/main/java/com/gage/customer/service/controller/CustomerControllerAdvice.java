package com.gage.customer.service.controller;

import com.gage.customer.service.exception.CustomerAlreadyExistsException;
import com.gage.customer.service.exception.NoFoundCustomerException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class CustomerControllerAdvice {
    @ExceptionHandler(CustomerAlreadyExistsException.class)
    public ResponseEntity<Object> handleValidationExceptions(CustomerAlreadyExistsException ex) {
        return new ResponseEntity<>(ex.getMessage(), ex.getStatus());
    }
    @ExceptionHandler(NoFoundCustomerException.class)
    public ResponseEntity<Object> handleValidationExceptions(NoFoundCustomerException ex) {
        return new ResponseEntity<>(ex.getMessage(), ex.getStatus());
    }
}
