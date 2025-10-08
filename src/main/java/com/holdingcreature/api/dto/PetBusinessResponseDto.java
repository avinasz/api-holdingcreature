package com.holdingcreature.api.dto;

import java.math.BigDecimal;

import javax.validation.constraints.NotEmpty;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data

public class PetBusinessResponseDto {
	@NotEmpty
	private String id;
	@NotEmpty
	private String name;
	@NotEmpty
	private Boolean verified;
	@NotEmpty
	private Boolean blueTick;
	@NotEmpty
	private String longitude;
	@NotEmpty
	private String latitude;

	private Long abnNumber;

	private String phoneNumber;

	private String email;

	private String address;

	private String distanceFromUserinKm;
	private String coverPicUrl;

}
