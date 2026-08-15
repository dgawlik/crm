package com.dgawlik.crm.common;

import org.springframework.http.HttpStatus;

public final class CrmException extends RuntimeException {

    public enum Code {
        VALIDATION_ERROR,
        CUSTOMER_EMAIL_ALREADY_EXISTS,
        CUSTOMER_NOT_FOUND,
        CUSTOMER_IS_INACTIVE
    }

    private final Code code;
    private final HttpStatus status;

    private CrmException(Code code, HttpStatus status, String message) {
        super(message);
        this.code = code;
        this.status = status;
    }

    public static CrmException validation(String message) {
        return new CrmException(Code.VALIDATION_ERROR, HttpStatus.BAD_REQUEST, message);
    }

    public static CrmException customerEmailAlreadyExists() {
        return new CrmException(Code.CUSTOMER_EMAIL_ALREADY_EXISTS, HttpStatus.CONFLICT,
                "A customer with this email already exists.");
    }

    public static CrmException customerNotFound() {
        return new CrmException(Code.CUSTOMER_NOT_FOUND, HttpStatus.NOT_FOUND, "Customer was not found.");
    }

    public static CrmException customerIsInactive() {
        return new CrmException(Code.CUSTOMER_IS_INACTIVE, HttpStatus.CONFLICT,
                "An opportunity can only be created for an active customer.");
    }

    public Code code() {
        return code;
    }

    public HttpStatus status() {
        return status;
    }
}

