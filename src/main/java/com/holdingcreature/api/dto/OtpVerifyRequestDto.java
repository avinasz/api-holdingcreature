package com.holdingcreature.api.dto;

import javax.validation.constraints.NotEmpty;

import lombok.Data;

@Data
public class OtpVerifyRequestDto {
	 
	    @NotEmpty
	    private String phoneNumber;
	    
	    private String code;
	    @NotEmpty
	    private String name;
	    @NotEmpty
	    private String email;
	    @NotEmpty
	    private String password;

}
