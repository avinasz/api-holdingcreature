package com.holdingcreature.api.constant;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum SparrowError {

    FIELD_MISSING(1000, "A required field is missing", HttpStatus.BAD_REQUEST),
    INVALID_IP_ADDRESS(1001, "Invalid IP Address", HttpStatus.FORBIDDEN),
    INVALID_TOKEN(1002, "Invalid Token", HttpStatus.FORBIDDEN),
    ACCOUNT_INACTIVE(1003, "Account Inactive", HttpStatus.FORBIDDEN),
    ACCOUNT_INACTIVE_1(1004, "Account Inactive", HttpStatus.FORBIDDEN),
    ACCOUNT_EXPIRED(1005, "Account has been expired", HttpStatus.FORBIDDEN),
    ACCOUNT_EXPIRED_1(1006, "Account has been expired", HttpStatus.FORBIDDEN),
    INVALID_RECEIVER(1007, "Invalid Receiver", HttpStatus.BAD_REQUEST),
    INVALID_SENDER(1008, "Invalid Sender", HttpStatus.BAD_REQUEST),
    TEXT_EMPTY(1010, "Text cannot be empty", HttpStatus.BAD_REQUEST),
    CREDIT_NOT_AVAILABLE(1011, "No Credits Available", HttpStatus.BAD_REQUEST),
    INSUFFICIENT_CREDIT(1012, "Insufficient Credits", HttpStatus.BAD_REQUEST);

    private final int code;
    private final String errorDescription;
    private final HttpStatus httpStatus;

    SparrowError(int code, String errorDescription, HttpStatus httpStatus) {
        this.code = code;
        this.errorDescription = errorDescription;
        this.httpStatus = httpStatus;
    }

    public static SparrowError getErrorDetail(int errorCode) {
        for (SparrowError sparrowError : SparrowError.values()) {
            if (sparrowError.getCode() == errorCode) {
                return sparrowError;
            }
        }
        return null;
    }


}
