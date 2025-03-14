package com.gage.customer.service.util;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ErrorCode {
    CUSTOMER_NOT_FOUND("BD001", "No found customer"),
    CUSTOMER_ALREADY_EXISTS("BD002", "Customer already exists"),
    REGION_NOT_FOUND("BD003", "No found region"),

    TOKEN_INVALID("SS001", "Token invalid"),
    ACCESS_DENIED("SS002", "Access denied");

    private final String code;
    private final String message;

}

