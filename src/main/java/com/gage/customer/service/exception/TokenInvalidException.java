package com.gage.customer.service.exception;

import com.gage.customer.service.util.ErrorCode;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public class TokenInvalidException extends RuntimeException{
    private final String code;
    private final HttpStatus status;

    public TokenInvalidException(ErrorCode errorCode, HttpStatus status) {
        super(errorCode.getMessage());
        this.code = errorCode.getCode();
        this.status = status;
    }
}
