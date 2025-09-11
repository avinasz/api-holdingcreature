package com.holdingcreature.api.controller;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.holdingcreature.api.constant.ErrorCode;
import com.holdingcreature.api.dto.ApiResponse;
import com.holdingcreature.api.dto.PetServiceAddDto;
import com.holdingcreature.api.model.PetService;
import com.holdingcreature.api.service.PetServiceService;
import com.holdingcreature.api.util.Urls;
@Controller
public class petServiceControiller {
	@Autowired
	PetServiceService petServiceService;

	@PostMapping(value = Urls.PET_SERVICE_ADD)
	public ResponseEntity<ApiResponse<?>> addPetService(@Valid @RequestBody PetServiceAddDto petService) {
		PetService petServiceToBeSaved = petServiceService.savePetService(petService);
		return ResponseEntity.ok(ApiResponse.forSuccess(ErrorCode.OK.getCode(), petServiceToBeSaved));
	}

	@DeleteMapping(value = Urls.PET_SERVICE_DELETE)
	public ResponseEntity<ApiResponse<?>> deletePetService(@PathVariable String petServiceId) {
		petServiceService.deletePetService(petServiceId);
		return ResponseEntity.ok(ApiResponse.forSuccessWithoutBody(ErrorCode.OK.getCode()));
	}
}
