package com.gage.customer.service.exception;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@Getter
@Setter
public class CustomerAlreadyExistsException extends RuntimeException{
    private final String code;
    private final HttpStatus status;

    public CustomerAlreadyExistsException(String code, HttpStatus status) {
        this.code = code;
        this.status = status;
    }
}
