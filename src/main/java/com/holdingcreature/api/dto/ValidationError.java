package com.holdingcreature.api.dto;

import lombok.Data;

@Data
public class ValidationError {
	
	private String field;
	private String value;
	private String message;

}
