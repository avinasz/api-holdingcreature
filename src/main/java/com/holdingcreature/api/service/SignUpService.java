package com.holdingcreature.api.service;

import javax.validation.Valid;

import com.holdingcreature.api.dto.OtpVerifyRequestDto;
import com.holdingcreature.api.model.PetBusiness;

public interface SignUpService {

	PetBusiness addPetBusinesswithUser(@Valid OtpVerifyRequestDto otpVerifyRequestDto);


}
