package com.holdingcreature.api.exception;

public class OtpException extends RuntimeException {
	   private int errorCode;
	    private String errorDescription;
	    private String message;

	    public OtpException(int errorCode, String errorDescription, String message) {
	        this.errorCode=errorCode;
	        this.errorDescription=errorDescription;
	        this.message=message;
	    }
	}

