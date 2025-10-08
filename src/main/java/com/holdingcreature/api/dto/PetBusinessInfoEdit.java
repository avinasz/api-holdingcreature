package com.holdingcreature.api.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class PetBusinessInfoEdit {
 public String petBusinessName;
	private String phoneNumber;
	private double longitude;
	private double latitude;
	private String parsedAddress;
	private String AbnNumber;
	private String email;
 

}
