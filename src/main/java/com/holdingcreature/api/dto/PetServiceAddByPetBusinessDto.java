package com.holdingcreature.api.dto;

import java.util.List;

import javax.validation.constraints.NotEmpty;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true
)
public class PetServiceAddByPetBusinessDto {
@NotEmpty
	private String petBusinessId;
@NotEmpty
	private List<String > petServiceId;

}
