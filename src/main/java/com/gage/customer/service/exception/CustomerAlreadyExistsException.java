package com.gage.customer.service.exception;

import com.gage.customer.service.util.ErrorCode;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@Getter
@Setter
public class CustomerAlreadyExistsException extends RuntimeException{
    private final String code;
    private final HttpStatus status;

    public CustomerAlreadyExistsException(ErrorCode errorCode, HttpStatus status) {
        super(errorCode.getMessage());
        this.code = errorCode.getCode();
        this.status = status;
    }
}
