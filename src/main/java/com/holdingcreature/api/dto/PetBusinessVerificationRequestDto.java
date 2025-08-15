package com.holdingcreature.api.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import javax.validation.constraints.NotEmpty;

@Data
@JsonIgnoreProperties(ignoreUnknown=true)
public class PetBusinessVerificationRequestDto {

    @NotEmpty
    private Integer petBusinessId;

    @NotEmpty
    private String verifiedBy;
}
