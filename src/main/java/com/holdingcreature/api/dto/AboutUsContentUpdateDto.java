package com.holdingcreature.api.dto;

import org.mapstruct.Mapper;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class AboutUsContentUpdateDto {
	
	private String id;
	
	private String title;
	
	private String description;
	
	private String type;
	
	private PetBusinessResponseDto petBusiness;
	
}
