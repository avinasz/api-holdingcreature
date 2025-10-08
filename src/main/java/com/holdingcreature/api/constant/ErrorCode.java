package com.holdingcreature.api.constant;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum ErrorCode {
    OK(0,"Ok",HttpStatus.OK),
   // BAD_REQUEST(400,HttpStatus.BAD_REQUEST),
    INVALID_OTP(600,"Please Provide Valid OTP",HttpStatus.BAD_REQUEST),
    OTP_ALREADY_SENT(601,"Please Wait For 10 Minutes to Retry",HttpStatus.BAD_REQUEST),
    INVALID_CREDENTIAL(602,"Please Provide Valid Credential",HttpStatus.BAD_REQUEST),
    PASSWORD_QUALITY_NOT_MET(603,"PLease Provide the Password that Contains Atleast 8 Characters With One Uppercase One Lowercase, " +
            "One Digit And One Special Character",HttpStatus.BAD_REQUEST),
    ALREADY_EXISTS(604,"Please Provide Another %S",HttpStatus.BAD_REQUEST),
    ALREADY_VERIFIED(605,"Please Provide Correct Id",HttpStatus.BAD_REQUEST),
    INVALID_DATA(606,"Please Provide Valid Data",HttpStatus.BAD_REQUEST),
    NOT_AUTHENTICATED(401,"Please Provide Valid Token", HttpStatus.UNAUTHORIZED),
    NOT_FOUND(404,"Please Provide Valid %S",HttpStatus.BAD_REQUEST),
    INTERNAL_SERVER_ERROR(500,"Please Contact Support Team",HttpStatus.INTERNAL_SERVER_ERROR);

    private final int code;
    private final String message;
    private final HttpStatus httpStatus;

    private ErrorCode(int code, String message, HttpStatus httpStatus){
        this.code=code;
        this.message=message;
        this.httpStatus=httpStatus;
    }


}

