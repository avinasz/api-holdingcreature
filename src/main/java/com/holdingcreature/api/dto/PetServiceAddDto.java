package com.holdingcreature.api.dto;

import javax.validation.constraints.NotEmpty;

import lombok.Data;
@Data
public class PetServiceAddDto {

@NotEmpty
private String description;
@NotEmpty
private String name;


}
