package com.gage.customer.service.controller;

import com.gage.customer.service.dto.ErrorResponseDTO;
import com.gage.customer.service.exception.CustomerAlreadyExistsException;
import com.gage.customer.service.exception.NoFoundCustomerException;
import com.gage.customer.service.exception.NoFoundRegionException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class CustomerControllerAdvice {
    @ExceptionHandler(CustomerAlreadyExistsException.class)
    public ResponseEntity<Object> handleValidationExceptions(CustomerAlreadyExistsException ex) {
        ErrorResponseDTO errorResponse = new ErrorResponseDTO(
                ex.getCode(),
                ex.getStatus().value(),
                ex.getMessage()
        );
        return new ResponseEntity<>(errorResponse, ex.getStatus());
    }
    @ExceptionHandler(NoFoundCustomerException.class)
    public ResponseEntity<Object> handleValidationExceptions(NoFoundCustomerException ex) {
        ErrorResponseDTO errorResponse = new ErrorResponseDTO(
                ex.getCode(),
                ex.getStatus().value(),
                ex.getMessage()
        );
        return new ResponseEntity<>(errorResponse, ex.getStatus());
    }
    @ExceptionHandler(NoFoundRegionException.class)
    public ResponseEntity<Object> handleValidationExceptions(NoFoundRegionException ex) {
        ErrorResponseDTO errorResponse = new ErrorResponseDTO(
                ex.getCode(),
                ex.getStatus().value(),
                ex.getMessage()
        );
        return new ResponseEntity<>(errorResponse, ex.getStatus());
    }
}
