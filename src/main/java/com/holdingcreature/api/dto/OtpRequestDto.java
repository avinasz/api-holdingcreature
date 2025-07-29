package com.holdingcreature.api.dto;

import javax.validation.constraints.NotEmpty;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class OtpRequestDto {
	@NotEmpty
	private String username;
	@NotEmpty
	private String password;
	@NotEmpty
	private String phoneNumber;
	@NotEmpty
	private String email;
	

}
