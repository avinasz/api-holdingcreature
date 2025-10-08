package com.holdingcreature.api.dto;

import java.util.List;

import javax.validation.constraints.NotEmpty;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;


import lombok.Data;


@Data
@JsonIgnoreProperties(ignoreUnknown=true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class LoginResponseDto {
    @NotEmpty
    private String id;
    @NotEmpty
    private String userName;
    @NotEmpty
    private String role;
    @NotEmpty
    private String name;
    @NotEmpty
    private String token;
    private List<PetBusinessResponseDto> petBusiness;
}
