package com.holdingcreature.api.dto;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import lombok.Data;
@Data
public class PetServiceEditDto {

	@NotEmpty
	private String description;
	
	@NotEmpty
	private String id;
	@NotNull
	private Double price;
	@NotEmpty
	private String duration;
	
	
}
