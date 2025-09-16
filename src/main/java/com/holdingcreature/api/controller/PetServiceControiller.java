package com.holdingcreature.api.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.holdingcreature.api.constant.ErrorCode;
import com.holdingcreature.api.dto.ApiResponse;
import com.holdingcreature.api.dto.PetServiceAddDto;
import com.holdingcreature.api.model.PetService;
import com.holdingcreature.api.repository.PetServiceRepo;
import com.holdingcreature.api.service.PetServiceService;
import com.holdingcreature.api.util.Urls;
@Controller
public class PetServiceControiller {
	@Autowired
	PetServiceService petServiceService;
	
	@Autowired
	PetServiceRepo petServiceRepo; 

	@PostMapping(value = Urls.PET_SERVICE_ADD)
	public ResponseEntity<ApiResponse<?>> addPetServiceByAdmin(@Valid @RequestBody PetServiceAddDto petService) {
		PetService petServiceToBeSaved = petServiceService.savePetService(petService);
		return ResponseEntity.ok(ApiResponse.forSuccess(ErrorCode.OK.getCode(), petServiceToBeSaved));
	}

	@DeleteMapping(value = Urls.PET_SERVICE_DELETE)
	public ResponseEntity<ApiResponse<?>> deletePetService(@PathVariable String petServiceId) {
		petServiceService.deletePetService(petServiceId);
		return ResponseEntity.ok(ApiResponse.forSuccessWithoutBody(ErrorCode.OK.getCode()));
	}
	
	@GetMapping(Urls.PET_SERVICE_READ)
	public ResponseEntity<ApiResponse<?>> getpetServices() {
		List<PetService> petServices = petServiceRepo.findPetServicesListAddedbyAdmin();
		
		
		return ResponseEntity.ok(ApiResponse.forSuccess(ErrorCode.OK.getCode(),
				petServices));
	}
	@GetMapping(Urls.PET_SERVICE_SEARCH_BY_NAME)
	public ResponseEntity<ApiResponse<?>> searchPetServicesByName(@RequestParam String searchText) {
		List<PetService> petServices = petServiceRepo.searchPetServiceByText(searchText);
		
		
		return ResponseEntity.ok(ApiResponse.forSuccess(ErrorCode.OK.getCode(),
				petServices));
	}
}
