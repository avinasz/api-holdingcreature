package com.holdingcreature.api.dto;

import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.util.List;

@Data
public class PetBusinessVerificationResponseDto {

    @NotEmpty
    private String id;
    @NotEmpty
    private String name;
    @NotEmpty
    private Boolean verified;
    @NotEmpty
    private List<String> notificationIds;
}
