package com.holdingcreature.api.dto;

import lombok.Data;

import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.validation.constraints.NotEmpty;

@Data
public class UserResponseDto {

    private String id;

    private String name;

    private String username;

    private String phoneNumber;

    private String email;

}
