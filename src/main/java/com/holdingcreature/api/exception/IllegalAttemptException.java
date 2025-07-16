package com.holdingcreature.api.exception;

import lombok.Data;

@Data
public class IllegalAttemptException extends RuntimeException{

    private int errorCode;
    private String errorDescription;
    private String message;

    public IllegalAttemptException(int errorCode, String errorDescription, String message) {
        this.errorCode=errorCode;
        this.errorDescription=errorDescription;
        this.message=message;
    }
}
