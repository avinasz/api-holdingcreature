package com.holdingcreature.api.dto;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.validation.constraints.NotEmpty;

import com.holdingcreature.api.model.PetBusiness;
import com.holdingcreature.api.model.PetService;

public class PetServiceDetailResponseDto {

	@NotEmpty
	private String id;

	@NotEmpty
	private BigDecimal price;

	@NotEmpty
	private int durationMinutes;

	@NotEmpty
	private String notes; // e.g., "Includes nail trimming", "Weekend surcharge applies"

}
