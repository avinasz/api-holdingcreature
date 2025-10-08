package com.holdingcreature.api.dto;

import javax.validation.constraints.NotEmpty;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class AboutUsContentRequestDto {
	@NotEmpty
	private String title;
	@NotEmpty
	private String description;
}
