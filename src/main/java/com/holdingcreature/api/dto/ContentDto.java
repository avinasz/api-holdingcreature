package com.holdingcreature.api.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ContentDto {
	
	private String id;
	
	private String title;
	
	private String description;
	
	private String type;
	
//	private RestaurantResponseDto restaurantDto;

}
